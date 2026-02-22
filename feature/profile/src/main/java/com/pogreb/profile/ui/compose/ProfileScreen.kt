package com.pogreb.profile.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pogreb.design.R
import com.pogreb.design.theme.AppTheme
import com.pogreb.design.theme.headline

@Composable
internal fun ProfileScreen(
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.background,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.body_in_development),
            style = MaterialTheme.typography.headline,
            color = MaterialTheme.colorScheme.onBackground,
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