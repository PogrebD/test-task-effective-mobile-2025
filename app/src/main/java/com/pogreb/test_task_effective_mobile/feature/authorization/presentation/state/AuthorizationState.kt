package com.pogreb.test_task_effective_mobile.feature.authorization.presentation.state

interface AuthorizationState {
    data object Initialize : AuthorizationState

    data class Content(
        val email: String,
        val password: String,
    ) : AuthorizationState
}