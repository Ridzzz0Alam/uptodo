package com.uptodo.app.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import java.security.SecureRandom

private val Context.dataStore by preferencesDataStore(name = "uptodo_prefs")

data class UserState(
    val loaded: Boolean = false,
    val onboardingDone: Boolean = false,
    val hasAccount: Boolean = false,
    val loggedIn: Boolean = false,
    val username: String = "",
    val displayName: String = "",
    val avatarPath: String? = null,
    val avatarVersion: Long = 0,
    val primaryColor: Long? = null,
    val font: String? = null,
    /** ThemeMode name: Light, Dark or System. */
    val themeMode: String? = null,
    /** Start of the running focus session (epoch millis), or null when focus mode is off. */
    val focusStartedAt: Long? = null,
    val sort: String = "time",
)

/**
 * Local account and app settings. The app has no server: the account lives on this device only,
 * with the password stored as a salted SHA-256 hash.
 */
class UserPrefs(private val context: Context) {
    private object K {
        val onboarding = booleanPreferencesKey("onboarding_done")
        val username = stringPreferencesKey("username")
        val passwordHash = stringPreferencesKey("password_hash")
        val salt = stringPreferencesKey("salt")
        val displayName = stringPreferencesKey("display_name")
        val loggedIn = booleanPreferencesKey("logged_in")
        val avatar = stringPreferencesKey("avatar_path")
        val avatarVersion = longPreferencesKey("avatar_version")
        val primary = longPreferencesKey("primary_color")
        val font = stringPreferencesKey("font")
        val themeMode = stringPreferencesKey("theme_mode")
        val focusStartedAt = longPreferencesKey("focus_started_at")
        val dndPrevFilter = longPreferencesKey("dnd_prev_filter")
        val sort = stringPreferencesKey("sort")
    }

    val state: Flow<UserState> = context.dataStore.data.map { p ->
        UserState(
            loaded = true,
            onboardingDone = p[K.onboarding] ?: false,
            hasAccount = p[K.username] != null,
            loggedIn = p[K.loggedIn] ?: false,
            username = p[K.username].orEmpty(),
            displayName = p[K.displayName] ?: p[K.username].orEmpty(),
            avatarPath = p[K.avatar],
            avatarVersion = p[K.avatarVersion] ?: 0,
            primaryColor = p[K.primary],
            font = p[K.font],
            themeMode = p[K.themeMode],
            focusStartedAt = p[K.focusStartedAt],
            sort = p[K.sort] ?: "time",
        )
    }

    private suspend fun edit(block: (androidx.datastore.preferences.core.MutablePreferences) -> Unit) {
        context.dataStore.edit(block)
    }

    suspend fun setOnboardingDone() = edit { it[K.onboarding] = true }

    suspend fun register(username: String, password: String) {
        val salt = ByteArray(16).also { SecureRandom().nextBytes(it) }.toHex()
        val hashed = hash(salt, password)
        edit {
            it[K.username] = username
            it[K.displayName] = username
            it[K.salt] = salt
            it[K.passwordHash] = hashed
            it[K.loggedIn] = true
            it[K.onboarding] = true
        }
    }

    /** Returns null on success, or an error message. */
    suspend fun login(username: String, password: String): String? {
        val p = context.dataStore.data.first()
        val stored = p[K.username] ?: return "No account on this device yet. Please register first."
        if (!stored.equals(username.trim(), ignoreCase = true)) return "Username not found."
        if (hash(p[K.salt].orEmpty(), password) != p[K.passwordHash]) return "Wrong password."
        edit { it[K.loggedIn] = true }
        return null
    }

    suspend fun loginWithBiometrics() = edit { it[K.loggedIn] = true }

    suspend fun logout() = edit { it[K.loggedIn] = false }

    suspend fun setDisplayName(name: String) = edit { it[K.displayName] = name }

    /** Returns null on success, or an error message. */
    suspend fun changePassword(old: String, new: String): String? {
        val p = context.dataStore.data.first()
        if (hash(p[K.salt].orEmpty(), old) != p[K.passwordHash]) return "Old password is incorrect."
        val salt = ByteArray(16).also { SecureRandom().nextBytes(it) }.toHex()
        val hashed = hash(salt, new)
        edit {
            it[K.salt] = salt
            it[K.passwordHash] = hashed
        }
        return null
    }

    suspend fun setAvatar(path: String?) = edit {
        if (path == null) it.remove(K.avatar) else it[K.avatar] = path
        it[K.avatarVersion] = System.currentTimeMillis()
    }

    suspend fun setPrimaryColor(argb: Long) = edit { it[K.primary] = argb }
    suspend fun setFont(name: String) = edit { it[K.font] = name }
    suspend fun setThemeMode(name: String) = edit { it[K.themeMode] = name }
    suspend fun setSort(sort: String) = edit { it[K.sort] = sort }

    suspend fun setFocusStartedAt(at: Long?) = edit {
        if (at == null) it.remove(K.focusStartedAt) else it[K.focusStartedAt] = at
    }

    suspend fun dndPreviousFilter(): Int? = context.dataStore.data.first()[K.dndPrevFilter]?.toInt()
    suspend fun setDndPreviousFilter(filter: Int?) = edit {
        if (filter == null) it.remove(K.dndPrevFilter) else it[K.dndPrevFilter] = filter.toLong()
    }

    private suspend fun hash(salt: String, password: String): String = withContext(Dispatchers.Default) {
        val spec = PBEKeySpec(password.toCharArray(), salt.toByteArray(), 120_000, 256)
        SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded.toHex()
    }

    private fun ByteArray.toHex() = joinToString("") { "%02x".format(it) }
}
