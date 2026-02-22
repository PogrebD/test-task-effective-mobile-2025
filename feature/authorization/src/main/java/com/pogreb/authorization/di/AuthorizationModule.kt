package com.pogreb.authorization.di

import androidx.lifecycle.ViewModelProvider
import com.pogreb.authorization.presentation.viewmodel.AuthorizationViewModelFactory
import dagger.Binds
import dagger.Module

@Module
interface AuthorizationModule {
    @Binds
    fun bindViewModelFactory(factory: AuthorizationViewModelFactory): ViewModelProvider.Factory
}