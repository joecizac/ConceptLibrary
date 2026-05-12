package com.jozze.conceptlibrary

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform