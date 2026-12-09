package xyz.lilsus.rayl.providers.rayl

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import xyz.lilsus.rayl.providers.rayl.experience.R
import xyz.lilsus.raylsuite.feature.onboarding.AgreementScreen

/** Rayl's wallet terms and key setup, on the shared onboarding screen the external wallets use. */
@Composable
internal fun RaylOnboarding(runtime: RaylRuntime) {
    val state = runtime.onboardingState
    val step by state.step.collectAsStateWithLifecycle()
    val hasAgreed by state.hasAgreed.collectAsStateWithLifecycle()
    val activity by state.activity.collectAsStateWithLifecycle()
    val working = activity == RaylSetupActivity.Working
    val message = when (activity) {
        RaylSetupActivity.Failed -> stringResource(R.string.rayl_setup_failed)
        RaylSetupActivity.Idle, RaylSetupActivity.Working -> null
    }
    when (step) {
        RaylOnboardingStep.Checking, RaylOnboardingStep.Complete -> RaylStatusScreen(message = null)

        RaylOnboardingStep.Agreement -> AgreementScreen(
            body = stringResource(R.string.rayl_onboarding_agreement_body),
            hasAgreed = hasAgreed,
            onAgreementChanged = state::setAgreement,
            onContinue = state::accept,
            onBack = null,
            isWorking = working,
            message = message,
            privacyPolicyUrl = runtime.configuration.legalLinks.privacyPolicyUrl,
            termsUrl = runtime.configuration.legalLinks.termsUrl
        )
    }
}
