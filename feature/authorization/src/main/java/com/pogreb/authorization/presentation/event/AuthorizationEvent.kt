package com.pogreb.authorization.presentation.event

sealed class AuthorizationEvent {
    data class OpenLink(val url: String) : AuthorizationEvent()
}