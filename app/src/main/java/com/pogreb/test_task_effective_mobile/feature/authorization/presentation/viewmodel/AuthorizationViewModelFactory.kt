package com.pogreb.test_task_effective_mobile.feature.authorization.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import javax.inject.Inject
import javax.inject.Provider
import kotlin.jvm.java

class AuthorizationViewModelFactory @Inject constructor(
    private val viewModelProvider: Provider<AuthorizationViewModel>
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthorizationViewModel::class.java)) {
            return viewModelProvider.get() as T
        }
        throw kotlin.IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}