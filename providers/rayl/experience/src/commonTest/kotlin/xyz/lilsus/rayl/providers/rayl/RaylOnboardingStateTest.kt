package xyz.lilsus.rayl.providers.rayl

import com.russhwolf.settings.MapSettings
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import xyz.lilsus.rayl.providers.rayl.integration.pocket.PocketSetup
import xyz.lilsus.rayl.providers.rayl.integration.pocket.PocketSetupResult

@OptIn(ExperimentalCoroutinesApi::class)
class RaylOnboardingStateTest {
    @Test
    fun theTermsMustBeAcceptedBeforeCreatingTheKey() = runTest {
        val setup = FakeSetup()
        val state = state(setup = setup)
        advanceUntilIdle()

        state.accept()
        advanceUntilIdle()
        assertEquals(RaylOnboardingStep.Agreement, state.step.value)
        assertEquals(0, setup.creates)

        state.setAgreement(true)
        state.accept()
        advanceUntilIdle()
        assertEquals(RaylOnboardingStep.Complete, state.step.value)
        assertEquals(1, setup.creates)
    }

    @Test
    fun completionIsRemembered() = runTest {
        val settings = MapSettings()
        state(settings).apply {
            advanceUntilIdle()
            setAgreement(true)
            accept()
            advanceUntilIdle()
        }

        var created = false
        val next = RaylOnboardingState(settings, this) {
            created = true
            FakeSetup()
        }
        advanceUntilIdle()

        assertEquals(RaylOnboardingStep.Complete, next.step.value)
        assertEquals(false, created)
    }

    @Test
    fun aStoredKeyOnlyNeedsTheTerms() = runTest {
        // The iOS Keychain keeps the key across a reinstall, while preferences are gone.
        val setup = FakeSetup(hasKey = true)
        val state = state(setup = setup)
        advanceUntilIdle()

        state.setAgreement(true)
        state.accept()
        advanceUntilIdle()

        assertEquals(RaylOnboardingStep.Complete, state.step.value)
        assertEquals(0, setup.creates)
    }

    @Test
    fun aFailureIsShownAndCanBeRetried() = runTest {
        val setup = FakeSetup(result = PocketSetupResult.Failed("keystore"))
        val state = agreed(setup)
        assertEquals(RaylSetupActivity.Failed, state.activity.value)
        assertEquals(RaylOnboardingStep.Agreement, state.step.value)

        setup.result = PocketSetupResult.Done
        state.accept()
        advanceUntilIdle()

        assertEquals(RaylOnboardingStep.Complete, state.step.value)
        assertEquals(RaylSetupActivity.Idle, state.activity.value)
    }

    @Test
    fun resetRunsTheSetupAgain() = runTest {
        val settings = MapSettings()
        agreed(FakeSetup(), settings).reset()

        val next = state(settings)
        advanceUntilIdle()

        assertEquals(RaylOnboardingStep.Agreement, next.step.value)
    }

    private fun TestScope.state(settings: MapSettings = MapSettings(), setup: FakeSetup = FakeSetup()) =
        RaylOnboardingState(settings, this) { setup }

    private fun TestScope.agreed(setup: FakeSetup, settings: MapSettings = MapSettings()) = state(settings, setup).apply {
        advanceUntilIdle()
        setAgreement(true)
        accept()
        advanceUntilIdle()
    }
}

private class FakeSetup(private val hasKey: Boolean = false, var result: PocketSetupResult = PocketSetupResult.Done) : PocketSetup {
    var creates = 0

    override suspend fun hasKey() = hasKey

    override suspend fun create(): PocketSetupResult {
        creates++
        return result
    }
}
