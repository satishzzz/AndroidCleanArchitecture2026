package com.example.mvvm_demo.domain.repository

import kotlinx.coroutines.flow.Flow

interface SecureStorageRepository {
    suspend fun saveString(key: String, value: String)
    fun getString(key: String): Flow<String?>

    suspend fun saveInt(key: String, value: Int)
    fun getInt(key: String): Flow<Int?>

    suspend fun saveBoolean(key: String, value: Boolean)
    fun getBoolean(key: String): Flow<Boolean?>

    suspend fun remove(key: String)
    suspend fun clearAll()
}