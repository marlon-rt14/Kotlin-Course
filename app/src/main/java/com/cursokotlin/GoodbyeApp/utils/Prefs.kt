package com.cursokotlin.GoodbyeApp.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "params")

object Prefs {
    private lateinit var datastore: DataStore<Preferences>

    fun init(context: Context){
        datastore = context.dataStore
    }

    // ---------------------------
    // Métodos genéricos
    // ---------------------------

    // Guardar valor
    suspend fun <T> save(key: Preferences.Key<T>, value: T) {
        datastore.edit { params -> params[key] = value  }
    }

    // Leer valor como Flow
    fun <T> getFlow(key: Preferences.Key<T>, default: T): Flow<T> {
        return datastore.data.map { prefs ->
            prefs[key] ?: default
        }
    }

    // Leer valor inmediato (suspend)
    suspend fun <T> getOnce(key: Preferences.Key<T>, default: T): T {
        return datastore.data.map { prefs ->
            prefs[key] ?: default
        }.firstOrNull() ?: default
    }

    // Borrar un valor
    suspend fun <T> remove(key: Preferences.Key<T>) {
        datastore.edit { prefs ->
            prefs.remove(key)
        }
    }

    // Limpiar todo
    suspend fun clear() {
        datastore.edit { prefs ->
            prefs.clear()
        }
    }
}