package com.core.datastore

import android.content.Context
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

class AndroidAppContext(val context: Context) : AppContext

actual val platformContextModule = module {
    single<AppContext> { AndroidAppContext(context = androidContext()) }
}