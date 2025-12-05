package com.demo.instagram

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlinx.coroutines.delay
import kotlin.system.exitProcess

fun main() = application {
    val autoCloseMillis = System.getenv("AUTO_CLOSE_MS")?.toLongOrNull()
    val hasExited = remember { mutableStateOf(false) }

    Window(onCloseRequest = ::exitApplication, title = "Demo Instagram") {
        MaterialTheme {
            App()
        }

        if (autoCloseMillis != null && !hasExited.value) {
            LaunchedEffect(autoCloseMillis) {
                delay(autoCloseMillis)
                hasExited.value = true
                exitProcess(0)
            }
        }
    }
}
