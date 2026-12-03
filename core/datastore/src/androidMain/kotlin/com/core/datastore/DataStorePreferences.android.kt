package com.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = dataStoreFileName
)

actual fun dataStorePreferences(context: AppContext?): DataStore<Preferences> {
    return (context as AndroidAppContext).context.dataStore
}