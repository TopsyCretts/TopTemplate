package org.top.template

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform