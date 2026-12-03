package com.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

expect fun dataStorePreferences(context: AppContext?): DataStore<Preferences>

internal const val dataStoreFileName = "pref.preferences_pb"