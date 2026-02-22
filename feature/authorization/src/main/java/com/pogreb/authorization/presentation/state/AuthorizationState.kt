package com.pogreb.authorization.presentation.state

interface AuthorizationState {
    data object Initialize : AuthorizationState

    data class Content(
        val email: String,
        val password: String,
    ) : AuthorizationState
}