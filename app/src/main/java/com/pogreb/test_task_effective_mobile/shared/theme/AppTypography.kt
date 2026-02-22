package com.pogreb.test_task_effective_mobile.shared.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle

@Immutable
data class AppTypography(
    val material: Typography,
    val headline: TextStyle,
    val button: TextStyle,
    val buttonSmall: TextStyle,
    val caption: TextStyle,
)
