package com.pogreb.test_task_effective_mobile.shared.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle

val androidx.compose.material3.Typography.headline: TextStyle
    @Composable
    get() = LocalAppTypography.current.headline

val androidx.compose.material3.Typography.button: TextStyle
    @Composable
    get() = LocalAppTypography.current.button

val androidx.compose.material3.Typography.buttonSmall: TextStyle
    @Composable
    get() = LocalAppTypography.current.buttonSmall

val androidx.compose.material3.Typography.caption: TextStyle
    @Composable
    get() = LocalAppTypography.current.caption
