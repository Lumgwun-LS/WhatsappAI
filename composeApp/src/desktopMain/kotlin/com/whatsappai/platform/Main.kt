package com.whatsappai.platform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.whatsappai.platform.ui.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "WhatsApp AI Automation Platform"
    ) {
        App()
    }
}
