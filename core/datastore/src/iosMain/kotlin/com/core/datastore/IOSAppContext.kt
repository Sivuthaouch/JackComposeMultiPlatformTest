package com.core.datastore

import org.koin.core.module.Module
import org.koin.dsl.module

class IOSAppContext : AppContext

actual val platformContextModule = module {
    single<AppContext> { IOSAppContext() }
}