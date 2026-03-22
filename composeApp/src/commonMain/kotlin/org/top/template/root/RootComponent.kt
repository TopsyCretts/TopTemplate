package org.top.template.root

import androidx.compose.runtime.Stable
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.backhandler.BackHandlerOwner
import org.top.main.presentation.MainComponent

@Stable
abstract class RootComponent : BackHandlerOwner {
    internal abstract val childStack: Value<ChildStack<*, Child>>

    internal abstract fun handleBack()

    internal sealed class Child {
        class Main(val component: MainComponent) : Child()
    }
}
