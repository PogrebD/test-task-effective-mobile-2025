package com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import javax.inject.Inject
import javax.inject.Provider

class CoursesViewModelFactory @Inject constructor(
    private val viewModelProvider: Provider<CoursesViewModel>
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CoursesViewModel::class.java)) {
            return viewModelProvider.get() as T
        }
        throw kotlin.IllegalArgumentException("Unknown ViewModel class: $modelClass")
    }
}