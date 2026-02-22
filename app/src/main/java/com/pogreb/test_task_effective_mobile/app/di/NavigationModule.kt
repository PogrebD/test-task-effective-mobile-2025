package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.authorization.presentation.AuthorizationRouter
import com.pogreb.test_task_effective_mobile.app.router.AuthorizationRouterImpl
import dagger.Binds
import dagger.Module

@Module
interface NavigationModule {

    @Binds
    fun bindAuthorizationRouter(impl: AuthorizationRouterImpl): AuthorizationRouter
}