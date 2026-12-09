package xyz.lilsus.rayl.providers.rayl

import com.russhwolf.settings.Settings
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import xyz.lilsus.rayl.providers.rayl.integration.pocket.PocketSetup
import xyz.lilsus.rayl.providers.rayl.integration.pocket.PocketSetupResult

/**
 * What Rayl's wallet needs before its first use: accepting its terms and generating its key on
 * this device. Rayl's app onboarding covers everything that is not specific to a wallet.
 */
internal sealed interface RaylOnboardingStep {
    /** Checking whether a key already exists on this device (e.g. iOS Keychain after reinstall). */
    data object Checking : RaylOnboardingStep

    /** The terms; continuing creates the pocket key (or opens the existing one). */
    data object Agreement : RaylOnboardingStep

    data object Complete : RaylOnboardingStep
}

internal enum class RaylSetupActivity {
    Idle,
    Working,
    Failed
}

internal class RaylOnboardingState(
    private val settings: Settings,
    private val scope: CoroutineScope,
    createSetup: () -> PocketSetup
) {
    private val setup = lazy(createSetup)

    /** A key that survived a reinstall (iOS Keychain) needs only the terms. */
    private var hasKey = false

    private val mutableStep = MutableStateFlow<RaylOnboardingStep>(
        if (settings.getBoolean(KEY_COMPLETE, false)) {
            RaylOnboardingStep.Complete
        } else {
            RaylOnboardingStep.Checking
        }
    )
    val step: StateFlow<RaylOnboardingStep> = mutableStep.asStateFlow()

    private val mutableHasAgreed = MutableStateFlow(false)
    val hasAgreed: StateFlow<Boolean> = mutableHasAgreed.asStateFlow()

    private val mutableActivity = MutableStateFlow(RaylSetupActivity.Idle)
    val activity: StateFlow<RaylSetupActivity> = mutableActivity.asStateFlow()

    init {
        if (mutableStep.value == RaylOnboardingStep.Checking) {
            scope.launch {
                try {
                    hasKey = setup.value.hasKey()
                } catch (error: CancellationException) {
                    throw error
                } catch (_: Exception) {
                    // Continuing reports the failure and can retry.
                }
                mutableStep.value = RaylOnboardingStep.Agreement
            }
        }
    }

    fun setAgreement(agreed: Boolean) {
        mutableHasAgreed.value = agreed
    }

    fun accept() {
        if (!mutableHasAgreed.value || mutableStep.value != RaylOnboardingStep.Agreement) return
        if (hasKey) {
            complete()
        } else {
            createKey()
        }
    }

    /** After the pocket was erased, its setup runs again on the next mount. */
    fun reset() {
        settings.remove(KEY_COMPLETE)
    }

    private fun createKey() {
        if (mutableActivity.value == RaylSetupActivity.Working) return
        mutableActivity.value = RaylSetupActivity.Working
        scope.launch {
            val result = try {
                setup.value.create()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                PocketSetupResult.Failed(error.message)
            }
            when (result) {
                PocketSetupResult.Done -> {
                    mutableActivity.value = RaylSetupActivity.Idle
                    complete()
                }

                is PocketSetupResult.Failed -> {
                    mutableActivity.value = RaylSetupActivity.Failed
                }
            }
        }
    }

    private fun complete() {
        settings.putBoolean(KEY_COMPLETE, true)
        mutableStep.value = RaylOnboardingStep.Complete
    }

    private companion object {
        const val KEY_COMPLETE = "rayl.pocket.onboarding.complete"
    }
}
