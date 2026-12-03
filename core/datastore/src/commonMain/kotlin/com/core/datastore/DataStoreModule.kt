package com.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformContextModule: Module

val dataStoreModule = module {
    single<DataStore<Preferences>> {
        dataStorePreferences(context = get())
    }
    single<DataStoreManager> {
        DataStoreManager(dataStore = get())
    }
}