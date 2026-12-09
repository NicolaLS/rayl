package xyz.lilsus.rayl.providers.rayl.integration.pocket

import fr.acinq.bitcoin.MnemonicCode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest

@OptIn(ExperimentalCoroutinesApi::class)
class PocketSetupTest {
    @Test
    fun createsAValidTwelveWordKeyAndConnects() = runTest {
        val keys = FakeKeyStore()
        val connector = FakeConnector()
        val setup = setup(keys, connector)

        assertFalse(setup.hasKey())
        assertEquals(PocketSetupResult.Done, setup.create())
        advanceUntilIdle()

        val stored = assertIs<PocketKeyLoad.Present>(keys.load()).key
        val words = stored.phrase.split(" ")
        assertEquals(12, words.size)
        MnemonicCode.validate(words)
        assertTrue(setup.hasKey())
        assertEquals(stored.phrase, connector.keys.single().phrase)
    }

    @Test
    fun everyCreatedKeyIsDifferent() = runTest {
        val first = FakeKeyStore().also { setup(it).create() }
        val second = FakeKeyStore().also { setup(it).create() }

        assertNotEquals(
            assertIs<PocketKeyLoad.Present>(first.load()).key.phrase,
            assertIs<PocketKeyLoad.Present>(second.load()).key.phrase
        )
    }

    @Test
    fun failsWhenTheKeyCannotBeStored() = runTest {
        val keys = FakeKeyStore(acceptAdds = false)
        val setup = setup(keys)

        assertIs<PocketSetupResult.Failed>(setup.create())
        assertFalse(setup.hasKey())
    }

    @Test
    fun neverReplacesAnExistingKey() = runTest {
        val existing = PocketKey("existing phrase")
        val keys = FakeKeyStore(existing)
        val setup = setup(keys)

        assertTrue(setup.hasKey())
        assertIs<PocketSetupResult.Failed>(setup.create())
        assertEquals("existing phrase", assertIs<PocketKeyLoad.Present>(keys.load()).key.phrase)
    }

    private fun TestScope.setup(keys: FakeKeyStore, connector: FakeConnector = FakeConnector()): PocketSetup = LocalPocketSetup(
        RaylPocket(
            keys = keys,
            connector = connector,
            eraseWalletData = { true },
            dispatcher = StandardTestDispatcher(testScheduler)
        )
    )
}
