package org.top.main.di

import com.arkivanov.decompose.ComponentContext
import org.top.main.presentation.DefaultMainComponent
import org.top.main.presentation.MainComponent
import org.koin.dsl.module

val mainModule = module {
    factory <MainComponent> { (componentContext: ComponentContext) ->
        DefaultMainComponent(
            componentContext = componentContext
        )
    }
}
