package xyz.lilsus.rayl

import android.app.Application
import androidx.camera.camera2.Camera2Config
import androidx.camera.core.CameraSelector
import androidx.camera.core.CameraXConfig
import xyz.lilsus.rayl.providers.rayl.enableRaylTimings
import xyz.lilsus.rayl.providers.spark.SparkEnvironment
import xyz.lilsus.raylsuite.core.network.initializeNetworkConnectivity
import xyz.lilsus.raylsuite.core.telemetry.TelemetryMode

class RaylApplication :
    Application(),
    CameraXConfig.Provider {

    override fun getCameraXConfig(): CameraXConfig = CameraXConfig.Builder
        .fromConfig(Camera2Config.defaultConfig())
        .setAvailableCamerasLimiter(CameraSelector.DEFAULT_BACK_CAMERA)
        .build()

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) enableRaylTimings()
        installRaylTelemetry(
            application = this,
            mode = when (BuildConfig.BUILD_TYPE) {
                "release" -> TelemetryMode.Upload

                // Logged under `RaylTelemetry`, never sent.
                "debug", "debugMainnet" -> TelemetryMode.Log

                // Automated builds (e2e, benchmark) must not report runs as usage.
                else -> TelemetryMode.Off
            },
            appVersion = BuildConfig.VERSION_NAME
        )
        initializeNetworkConnectivity(this)
        val configuration = androidRaylConfiguration()
        startConfiguredWalletEarly(this, configuration.environment, configuration.breezApiKey)
    }
}

internal data class AndroidRaylConfiguration(
    val environment: SparkEnvironment,
    val breezApiKey: String? = null
)
