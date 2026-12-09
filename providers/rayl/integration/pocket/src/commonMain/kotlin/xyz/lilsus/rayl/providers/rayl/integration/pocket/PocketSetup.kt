package xyz.lilsus.rayl.providers.rayl.integration.pocket

import fr.acinq.bitcoin.MnemonicCode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import xyz.lilsus.raylsuite.core.telemetry.RaylTrace

sealed interface PocketSetupResult {
    /** The key is stored and the pocket is connecting. */
    data object Done : PocketSetupResult

    data class Failed(val detail: String?) : PocketSetupResult
}

/**
 * Sets up the pocket key on this device by generating a 12-word BIP-39 recovery phrase.
 * This device holds its only copy; Settings show the phrase so the user can back it up.
 */
interface PocketSetup {
    /** Whether the pocket already has a key, so no setup is needed. */
    suspend fun hasKey(): Boolean

    /** Generates a key on this device, stores it, and starts the pocket. */
    suspend fun create(): PocketSetupResult
}

/** Creates a [PocketSetup] that generates the pocket's key locally on this device. */
fun createPocketSetup(pocket: RaylPocket): PocketSetup = LocalPocketSetup(pocket)

internal class LocalPocketSetup(private val pocket: RaylPocket) : PocketSetup {
    private val lock = Mutex()

    override suspend fun hasKey(): Boolean = pocket.hasKey()

    override suspend fun create(): PocketSetupResult = lock.withLock {
        val result = try {
            val words = MnemonicCode.toMnemonics(secureRandomBytes(PHRASE_ENTROPY_BYTES))
            if (pocket.install(PocketKey(words.joinToString(" ")))) {
                PocketSetupResult.Done
            } else {
                PocketSetupResult.Failed("The key could not be stored")
            }
        } catch (error: CancellationException) {
            throw error
        } catch (error: Exception) {
            PocketSetupResult.Failed(error.message)
        }
        result.also { RaylTrace.debug("pocket setup: $it") }
    }
}

/** Twelve words (128 bits of BIP-39 entropy). */
private const val PHRASE_ENTROPY_BYTES = 16
