package com.jack.multiplatform

import android.app.Application
import com.ig.coremultiplatform.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(androidContext = this@MyApplication)
            androidLogger()
        }
    }
}