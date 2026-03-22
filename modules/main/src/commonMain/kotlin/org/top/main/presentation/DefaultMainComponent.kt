package org.top.main.presentation

import com.arkivanov.decompose.ComponentContext

internal class DefaultMainComponent(
    componentContext: ComponentContext,
) : MainComponent, ComponentContext by componentContext
