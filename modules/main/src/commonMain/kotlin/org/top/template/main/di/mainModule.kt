package org.top.template.main.di

import com.arkivanov.decompose.ComponentContext
import org.top.template.main.presentation.DefaultMainComponent
import org.top.template.main.presentation.MainComponent
import org.koin.dsl.module

val mainModule = module {
    factory <MainComponent> { (componentContext: ComponentContext) ->
        DefaultMainComponent(
            componentContext = componentContext
        )
    }
}
