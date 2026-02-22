package com.pogreb.test_task_effective_mobile.feature.profile.presentation.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pogreb.test_task_effective_mobile.shared.theme.AppTheme
import com.pogreb.test_task_effective_mobile.shared.theme.headline

@Composable
internal fun ProfileScreen(
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.background,
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Этот экран не реализован",
            style = MaterialTheme.typography.headline,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}


@Preview(
    showBackground = true,
    backgroundColor = 0xFF151515
)
@Composable
private fun PreviewProfileScreen() {
    AppTheme {
        ProfileScreen()
    }
}