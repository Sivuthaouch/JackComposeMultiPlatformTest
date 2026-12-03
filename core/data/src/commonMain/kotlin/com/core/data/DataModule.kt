package com.core.data

import com.core.datastore.dataStoreModule
import com.core.datastore.platformContextModule
import com.core.network.networkModule
import org.koin.dsl.module

val dataModule = module {
    includes(
        networkModule,
        dataStoreModule,
        platformContextModule
    )
}