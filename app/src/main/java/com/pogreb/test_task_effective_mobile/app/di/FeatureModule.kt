package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.test_task_effective_mobile.feature.authorization.di.AuthorizationComponent
import com.pogreb.test_task_effective_mobile.feature.authorization.di.DaggerAuthorizationComponent
import com.pogreb.test_task_effective_mobile.feature.courses.di.CoursesComponent
import com.pogreb.test_task_effective_mobile.feature.courses.di.DaggerCoursesComponent
import com.pogreb.test_task_effective_mobile.feature.favorites.di.DaggerFavoriteComponent
import com.pogreb.test_task_effective_mobile.feature.favorites.di.FavoriteComponent
import com.pogreb.test_task_effective_mobile.feature.profile.di.DaggerProfileComponent
import com.pogreb.test_task_effective_mobile.feature.profile.di.ProfileComponent
import dagger.Module
import dagger.Provides

@Module
class FeatureModule {

    @Provides
    fun provideAuthorizationComponent(dependencies: AuthorizationComponent.Dependencies): AuthorizationComponent =
        DaggerAuthorizationComponent.builder().dependencies(dependencies).build()

    @Provides
    fun provideCoursesComponent(dependencies: CoursesComponent.Dependencies): CoursesComponent =
        DaggerCoursesComponent.builder().dependencies(dependencies).build()

    @Provides
    fun provideProfileComponent(): ProfileComponent =
        DaggerProfileComponent.builder().build()

    @Provides
    fun provideFavoriteComponent(dependencies: FavoriteComponent.Dependencies): FavoriteComponent =
        DaggerFavoriteComponent.builder().dependencies(dependencies).build()

}