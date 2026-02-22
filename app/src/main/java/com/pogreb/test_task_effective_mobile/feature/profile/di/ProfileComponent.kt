package com.pogreb.test_task_effective_mobile.feature.profile.di

import com.pogreb.test_task_effective_mobile.feature.profile.presentation.ui.ProfileFragment
import dagger.Component

@Component
interface ProfileComponent {
    fun inject(target: ProfileFragment)

    @Component.Builder
    interface Builder {

        fun build(): ProfileComponent
    }
}