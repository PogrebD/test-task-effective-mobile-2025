package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.test_task_effective_mobile.app.router.AuthorizationRouterImpl
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.AuthorizationRouter
import dagger.Binds
import dagger.Module

@Module
interface NavigationModule {

    @Binds
    fun bindAuthorizationRouter(impl: AuthorizationRouterImpl): AuthorizationRouter
}