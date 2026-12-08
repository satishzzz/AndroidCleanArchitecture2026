package com.example.mvvm_demo.data.local.datastore


import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.secureDataStore by preferencesDataStore(name = "secure_prefs")