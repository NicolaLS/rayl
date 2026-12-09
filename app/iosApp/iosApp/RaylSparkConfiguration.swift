import Foundation
import Shared

func configureRaylSpark() {
#if DEBUG
    RaylEarlyStartKt.enableRaylTimings()
    let debugTools = true
#else
    let debugTools = false
#endif
    // Anonymous usage data: sent by the store app only. Debug builds log it under
    // `RaylTelemetry`; automated builds must not report their runs as usage.
#if RAYL_E2E
    let usageData = "off"
#elseif DEBUG
    let usageData = "log"
#else
    let usageData = "upload"
#endif
    // Before `RaylIosApp` exists: creating it already reports the first onboarding step.
    RaylTelemetryKt.configureRaylTelemetry(
        mode: usageData,
        appVersion: Bundle.main.object(forInfoDictionaryKey: "CFBundleShortVersionString") as? String ?? "0.0.0"
    )
#if RAYL_DEBUG && RAYL_PRODUCTION
#error("Rayl environment conditions are contradictory")
#elseif RAYL_DEBUG
    RaylIosApp.shared.configureSpark(
        environment: SparkEnvironment.debug,
        breezApiKey: nil,
        debugTools: debugTools
    )
#elseif RAYL_PRODUCTION
    let breezApiKey = (Bundle.main.object(forInfoDictionaryKey: "RaylBreezAPIKey") as? String)?
        .trimmingCharacters(in: .whitespacesAndNewlines)
#if DEBUG
    // The Mainnet debug app: fail loudly instead of a pocket that can never connect.
    if breezApiKey?.isEmpty != false {
        fatalError("Set RAYL_BREEZ_API_KEY in your environment (direnv) and rebuild")
    }
#endif
    RaylIosApp.shared.configureSpark(
        environment: SparkEnvironment.production,
        breezApiKey: breezApiKey,
        debugTools: debugTools
    )
#else
#error("A Rayl environment compilation condition is required")
#endif
}
