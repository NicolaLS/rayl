package xyz.lilsus.rayl.providers.rayl.integration.pocket

/**
 * The pocket's 12-word BIP-39 recovery phrase, generated on this device and kept in device-only
 * platform storage so launches and payments never prompt. Settings show it so the user can back
 * it up or import it into another Spark wallet.
 */
class PocketKey internal constructor(internal val phrase: String) {
    override fun toString(): String = "PocketKey(<redacted>)"

    internal companion object {
        // Older releases prefixed device-generated phrases to distinguish them from passkey-derived ones.
        private const val LEGACY_WITHOUT_PASSKEY_PREFIX = "without-passkey:"

        fun fromStored(stored: String): PocketKey =
            PocketKey(stored.removePrefix(LEGACY_WITHOUT_PASSKEY_PREFIX))
    }
}

internal sealed interface PocketKeyLoad {
    data class Present(val key: PocketKey) : PocketKeyLoad

    /** No key was ever stored: the pocket needs setup. */
    data object Absent : PocketKeyLoad

    /** A key may exist but cannot be read now; never replace it without the user's choice. */
    data object Unavailable : PocketKeyLoad
}

/** The pocket's recovery phrase, or `null` when none is stored or readable. */
internal suspend fun PocketKeyStore.recoveryPhrase(): String? =
    (load() as? PocketKeyLoad.Present)?.key?.phrase

internal interface PocketKeyStore {
    suspend fun load(): PocketKeyLoad

    /** Stores [key] only if no key exists; an existing key is never replaced. */
    suspend fun add(key: PocketKey): Boolean

    suspend fun delete(): Boolean
}

internal expect fun secureRandomBytes(size: Int): ByteArray
