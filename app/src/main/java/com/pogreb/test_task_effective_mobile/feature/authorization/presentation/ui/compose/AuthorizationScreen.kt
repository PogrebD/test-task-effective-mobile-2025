package com.pogreb.test_task_effective_mobile.feature.authorization.presentation.ui.compose

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.state.AuthorizationState
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.viewmodel.AuthorizationViewModel

@Composable
internal fun AuthorizationScreen(
    viewModel: AuthorizationViewModel,
    onLoginClick: () -> Unit,
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initialize()
    }

    Scaffold { paddingValues ->
        when (val currentState = state) {
            is AuthorizationState.Initialize -> {}

            is AuthorizationState.Content ->
                AuthorizationContent(
                    modifier = Modifier
                        .padding(paddingValues),
                    email = currentState.email,
                    password = currentState.password,
                    buttonEnabled = viewModel.getAvailabilityButton(),
                    onEmailValueChange = { viewModel.updateEmail(it) },
                    onPasswordValueChange = { viewModel.updatePassword(it) },
                    onLoginClick = onLoginClick,
                    onVKLoginClick = viewModel::onVkLinkClick,
                    onOKLoginClick = viewModel::onOkLinkClick,
                )
        }
    }
}