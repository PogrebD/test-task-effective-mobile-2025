package com.pogreb.test_task_effective_mobile.feature.authorization.di

import androidx.lifecycle.ViewModelProvider
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.viewmodel.AuthorizationViewModelFactory
import dagger.Binds
import dagger.Module

@Module
interface AuthorizationModule {
    @Binds
    fun bindViewModelFactory(factory: AuthorizationViewModelFactory): ViewModelProvider.Factory
}