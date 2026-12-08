package com.example.mvvm_demo.data.repository


import android.content.Context
import androidx.datastore.preferences.core.*
import com.example.mvvm_demo.data.local.crypto.CryptoManager
import com.example.mvvm_demo.data.local.datastore.secureDataStore
import com.example.mvvm_demo.domain.repository.SecureStorageRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureStorageRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val cryptoManager: CryptoManager
) : SecureStorageRepository {

    // ---------- STRING ----------
    override suspend fun saveString(key: String, value: String) {
        val encrypted = cryptoManager.encrypt(value)
        context.secureDataStore.edit { prefs ->
            prefs[stringPreferencesKey(key)] = encrypted
        }
    }

    override fun getString(key: String): Flow<String?> =
        context.secureDataStore.data.map { prefs ->
            prefs[stringPreferencesKey(key)]?.let { cryptoManager.decrypt(it) }
        }

    // ---------- INT ----------
    override suspend fun saveInt(key: String, value: Int) {
        val encrypted = cryptoManager.encrypt(value.toString())
        context.secureDataStore.edit { prefs ->
            prefs[stringPreferencesKey(key)] = encrypted
        }
    }

    override fun getInt(key: String): Flow<Int?> =
        context.secureDataStore.data.map { prefs ->
            prefs[stringPreferencesKey(key)]?.let { cryptoManager.decrypt(it).toIntOrNull() }
        }

    // ---------- BOOLEAN ----------
    override suspend fun saveBoolean(key: String, value: Boolean) {
        val encrypted = cryptoManager.encrypt(value.toString())
        context.secureDataStore.edit { prefs ->
            prefs[stringPreferencesKey(key)] = encrypted
        }
    }

    override fun getBoolean(key: String): Flow<Boolean?> =
        context.secureDataStore.data.map { prefs ->
            prefs[stringPreferencesKey(key)]?.let {
                cryptoManager.decrypt(it).toBooleanStrictOrNull()
            }
        }

    // ---------- REMOVE / CLEAR ----------
    override suspend fun remove(key: String) {
        context.secureDataStore.edit { it.remove(stringPreferencesKey(key)) }
    }

    override suspend fun clearAll() {
        context.secureDataStore.edit { it.clear() }
    }
}