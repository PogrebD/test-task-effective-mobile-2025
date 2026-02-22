package com.pogreb.design.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle

val Typography.headline: TextStyle
    @Composable
    get() = LocalAppTypography.current.headline

val Typography.button: TextStyle
    @Composable
    get() = LocalAppTypography.current.button

val Typography.buttonSmall: TextStyle
    @Composable
    get() = LocalAppTypography.current.buttonSmall

val Typography.caption: TextStyle
    @Composable
    get() = LocalAppTypography.current.caption
