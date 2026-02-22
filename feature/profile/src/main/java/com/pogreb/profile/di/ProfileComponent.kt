package com.pogreb.profile.di

import com.pogreb.profile.ui.ProfileFragment
import dagger.Component

@Component
interface ProfileComponent {
    fun inject(target: ProfileFragment)

    @Component.Builder
    interface Builder {

        fun build(): ProfileComponent
    }
}