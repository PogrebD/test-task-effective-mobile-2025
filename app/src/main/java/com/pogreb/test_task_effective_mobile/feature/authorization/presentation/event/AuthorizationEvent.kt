package com.pogreb.test_task_effective_mobile.feature.authorization.presentation.event

sealed class AuthorizationEvent {
    data class OpenLink(val url: String) : AuthorizationEvent()
}