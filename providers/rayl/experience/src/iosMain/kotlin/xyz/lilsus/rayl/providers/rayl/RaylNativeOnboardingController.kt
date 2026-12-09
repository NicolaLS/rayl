package xyz.lilsus.rayl.providers.rayl

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import xyz.lilsus.raylsuite.feature.onboarding.nativeOnboardingText

/**
 * Rayl's wallet onboarding for SwiftUI. [stage] is `checking` or `agreement`;
 * [message] is a failure to show, and [isWorking] is set while the key is being created.
 */
data class RaylNativeOnboardingSnapshot(
    val stage: String,
    val agreementTitle: String,
    val agreementBody: String,
    val agreementCheckboxTitle: String,
    val agreementNextTitle: String,
    val privacyTitle: String,
    val privacyPolicyUrl: String?,
    val termsTitle: String,
    val termsUrl: String?,
    val hasAgreed: Boolean,
    val isWorking: Boolean,
    val message: String?
)

/** Rayl's wallet terms and key setup on iOS; Kotlin keeps the state, SwiftUI renders it. */
class RaylNativeOnboardingController internal constructor(private val runtime: RaylRuntime) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val state = runtime.onboardingState

    fun observe(onChange: (RaylNativeOnboardingSnapshot) -> Unit): () -> Unit {
        val job = scope.launch {
            combine(
                state.step,
                state.hasAgreed,
                state.activity,
                runtime.languageRepository.preference
            ) { step, agreed, activity, _ ->
                val common = nativeOnboardingText()
                RaylNativeOnboardingSnapshot(
                    stage = when (step) {
                        RaylOnboardingStep.Checking, RaylOnboardingStep.Complete -> "checking"
                        RaylOnboardingStep.Agreement -> "agreement"
                    },
                    agreementTitle = common.agreementTitle,
                    agreementBody = text("rayl_onboarding_agreement_body"),
                    agreementCheckboxTitle = common.agreementCheckbox,
                    agreementNextTitle = common.agreementContinue,
                    privacyTitle = common.privacy,
                    privacyPolicyUrl = runtime.configuration.legalLinks.privacyPolicyUrl,
                    termsTitle = common.terms,
                    termsUrl = runtime.configuration.legalLinks.termsUrl,
                    hasAgreed = agreed,
                    isWorking = activity == RaylSetupActivity.Working,
                    message = when (activity) {
                        RaylSetupActivity.Failed -> text("rayl_setup_failed")
                        RaylSetupActivity.Idle, RaylSetupActivity.Working -> null
                    }
                )
            }.collect(onChange)
        }
        return { job.cancel() }
    }

    fun setAgreement(agreed: Boolean) = state.setAgreement(agreed)

    fun accept() = state.accept()

    fun clear() {
        scope.coroutineContext[Job]?.cancel()
    }
}
