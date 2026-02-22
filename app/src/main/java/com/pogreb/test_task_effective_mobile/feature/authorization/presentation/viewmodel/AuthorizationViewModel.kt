package com.pogreb.test_task_effective_mobile.feature.authorization.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.event.AuthorizationEvent
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.state.AuthorizationState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class AuthorizationViewModel @Inject constructor() : ViewModel() {
    companion object {
        private const val VK_URL = "https://vk.com/"
        private const val OK_URL = "https://ok.ru/"
    }

    private val _state = MutableStateFlow<AuthorizationState>(AuthorizationState.Initialize)
    val state: StateFlow<AuthorizationState> = _state.asStateFlow()

    private val _event = MutableSharedFlow<AuthorizationEvent>()
    val event: SharedFlow<AuthorizationEvent> = _event.asSharedFlow()

    fun initialize() {
        _state.update {
            AuthorizationState.Content(
                email = "",
                password = "",
            )
        }
    }

    fun updateEmail(email: String) {
        _state.update { currentState ->
            if (currentState is AuthorizationState.Content) {
                currentState.copy(
                    email = email
                )
            } else currentState
        }
    }

    fun updatePassword(password: String) {
        _state.update { currentState ->
            if (currentState is AuthorizationState.Content) {
                currentState.copy(
                    password = password
                )
            } else currentState
        }
    }

    fun getAvailabilityButton(): Boolean =
        when (val currentState = _state.value) {
            is AuthorizationState.Content ->
                currentState.email.isNotEmpty() &&
                        currentState.password.isNotEmpty() &&
                        validatedEmail(currentState.email)

            else -> false
        }

    private fun validatedEmail(email: String): Boolean {
        val regex = Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
        return regex.matches(email)
    }

    fun onVkLinkClick() {
        viewModelScope.launch { _event.emit(AuthorizationEvent.OpenLink(VK_URL)) }
    }

    fun onOkLinkClick() {
        viewModelScope.launch { _event.emit(AuthorizationEvent.OpenLink(OK_URL)) }
    }
}