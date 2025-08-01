package com.example.authdashboard

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun AuthDashboardTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        typography = Typography(),
        content = content
    )
}
