package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.authorization.di.AuthorizationComponent
import com.pogreb.authorization.di.AuthorizationComponentProvider
import com.pogreb.courses.di.CoursesComponent
import com.pogreb.courses.di.CoursesComponentProvider
import com.pogreb.favorite.di.FavoriteComponent
import com.pogreb.favorite.di.FavoriteComponentProvider
import com.pogreb.profile.di.ProfileComponent
import com.pogreb.profile.di.ProfileComponentProvider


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