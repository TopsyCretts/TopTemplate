package org.top.template.composeapp.init

import org.koin.core.KoinApplication
import org.top.template.composeapp.di.appModule
import org.koin.core.context.startKoin

@Suppress("Unused")
fun initKoin(): KoinApplication {
    return startKoin {
        modules(
            appModule
        )
    }
}
