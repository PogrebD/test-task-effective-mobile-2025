package com.pogreb.test_task_effective_mobile.feature.authorization.di

import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.AuthorizationRouter
import com.pogreb.test_task_effective_mobile.feature.authorization.presentation.ui.AuthorizationFragment
import dagger.Component
import javax.inject.Inject

@Component(
    modules = [
        AuthorizationModule::class,
    ],
    dependencies = [
        AuthorizationComponent.Dependencies::class,
    ],
)
interface AuthorizationComponent {
    fun inject(target: AuthorizationFragment)

    @Component.Builder
    interface Builder {
        fun dependencies(dependencies: Dependencies): Builder

        fun build(): AuthorizationComponent
    }

    class Dependencies @Inject constructor(
        val router: AuthorizationRouter,
    )
}