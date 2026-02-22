package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.test_task_effective_mobile.feature.authorization.di.AuthorizationComponent
import com.pogreb.test_task_effective_mobile.feature.authorization.di.AuthorizationComponentProvider
import com.pogreb.test_task_effective_mobile.feature.courses.di.CoursesComponent
import com.pogreb.test_task_effective_mobile.feature.courses.di.CoursesComponentProvider
import com.pogreb.test_task_effective_mobile.feature.favorites.di.FavoriteComponent
import com.pogreb.test_task_effective_mobile.feature.favorites.di.FavoriteComponentProvider
import com.pogreb.test_task_effective_mobile.feature.profile.di.ProfileComponent
import com.pogreb.test_task_effective_mobile.feature.profile.di.ProfileComponentProvider

interface ComponentProvider :
    AuthorizationComponentProvider,
    CoursesComponentProvider,
    ProfileComponentProvider,
    FavoriteComponentProvider {
    override fun provideAuthorizationComponent(): AuthorizationComponent
    override fun provideCoursesComponent(): CoursesComponent
    override fun provideProfileComponent(): ProfileComponent
    override fun provideFavoriteComponent(): FavoriteComponent
}