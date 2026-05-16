package org.mercantil.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform