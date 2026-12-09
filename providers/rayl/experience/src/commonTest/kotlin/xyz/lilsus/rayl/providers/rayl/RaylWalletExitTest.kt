package xyz.lilsus.rayl.providers.rayl

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest

/** Leaving Rayl's wallet, SPEC-wallet-lifecycle "The Rayl pocket" (PR-09). */
class RaylWalletExitTest {
    @Test
    fun usingAnotherWalletClosesThePocketButKeepsItsKey() = runTest {
        val pocket = FakePocket()
        val exit = exit(pocket)

        assertTrue(exit.useWallet("blink"))

        assertEquals(RaylExit.Done, exit.state.value)
        assertEquals(RaylExitTarget.Wallet("blink"), exit.target)
        assertEquals(listOf("stop session", "close"), pocket.calls)
    }

    @Test
    fun onlyADebugBuildCanEraseTheKey() = runTest {
        val release = FakePocket()
        exit(release, canErase = false).erase()
        assertEquals(emptyList(), release.calls)

        val debug = FakePocket()
        val exit = exit(debug, canErase = true)
        exit.erase()
        assertEquals(listOf("stop session", "erase"), debug.calls)
        assertEquals(RaylExitTarget.Erased, exit.target)
    }

    @Test
    fun aNewPocketIsStartedOnlyWhenTheKeyCannotBeRead() = runTest {
        val readable = FakePocket(keyUnreadable = false)
        exit(readable).startNewPocket()
        assertEquals(emptyList(), readable.calls)

        val lost = FakePocket(keyUnreadable = true)
        val exit = exit(lost)
        exit.startNewPocket()

        assertEquals(listOf("stop session", "erase"), lost.calls)
        assertEquals(RaylExitTarget.Erased, exit.target)
    }

    @Test
    fun theWalletCannotBeLeftWhileAPaymentIsBeingSubmitted() = runTest {
        // Leaving resets the payment session; mid-payment that would lose its outcome (PR-04).
        val pocket = FakePocket(keyUnreadable = true)
        val exit = exit(pocket, canErase = true, busy = true)

        assertFalse(exit.useWallet("nwc"))
        exit.erase()
        exit.startNewPocket()

        assertEquals(RaylExit.None, exit.state.value)
        assertEquals(emptyList(), pocket.calls)
    }

    @Test
    fun aSecondRequestWhileLeavingIsIgnored() = runTest {
        // E.g. a double tap on "Use another wallet", then "Erase" before the pocket has closed.
        val closing = CompletableDeferred<Unit>()
        val pocket = FakePocket(closing = closing)
        val exit = exit(pocket, canErase = true)

        exit.useWallet("blink")
        assertEquals(RaylExit.Working, exit.state.value)
        assertFalse(exit.useWallet("nwc"))
        exit.erase()
        closing.complete(Unit)
        testScheduler.runCurrent()

        assertEquals(RaylExit.Done, exit.state.value)
        assertEquals(RaylExitTarget.Wallet("blink"), exit.target)
        assertEquals(listOf("stop session", "close"), pocket.calls)
    }

    @Test
    fun aFailedEraseCanBeRetriedAndIsNotReportedAsDone() = runTest {
        val pocket = FakePocket(eraseSucceeds = false)
        val exit = exit(pocket, canErase = true)

        exit.erase()
        assertEquals(RaylExit.Failed, exit.state.value)

        pocket.eraseSucceeds = true
        exit.retry()
        assertEquals(RaylExit.Done, exit.state.value)
        assertEquals(RaylExitTarget.Erased, exit.target)
    }

    private fun TestScope.exit(pocket: FakePocket, canErase: Boolean = false, busy: Boolean = false) = RaylWalletExit(
        scope = backgroundScope,
        canErase = canErase,
        keyUnreadable = { pocket.keyUnreadable },
        isBusy = { busy },
        stopSession = { pocket.calls += "stop session" },
        closePocket = {
            pocket.closing?.await()
            pocket.calls += "close"
        },
        erasePocket = {
            pocket.calls += "erase"
            pocket.eraseSucceeds
        }
    )
}

private class FakePocket(
    val keyUnreadable: Boolean = false,
    var eraseSucceeds: Boolean = true,
    val closing: CompletableDeferred<Unit>? = null
) {
    val calls = mutableListOf<String>()
}
