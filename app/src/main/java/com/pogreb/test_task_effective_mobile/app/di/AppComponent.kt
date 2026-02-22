package com.pogreb.test_task_effective_mobile.app.di

import android.content.Context
import com.pogreb.test_task_effective_mobile.app.ui.MainActivity
import com.pogreb.test_task_effective_mobile.feature.authorization.di.AuthorizationComponent
import com.pogreb.test_task_effective_mobile.feature.courses.di.CoursesComponent
import com.pogreb.test_task_effective_mobile.feature.favorites.di.FavoriteComponent
import com.pogreb.test_task_effective_mobile.feature.profile.di.ProfileComponent
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton


@Singleton
@Component(
    modules = [
        AppModule::class
    ]
)
interface AppComponent {
    fun inject(target: MainActivity)

    fun authorizationComponent(): AuthorizationComponent
    fun coursesComponent(): CoursesComponent
    fun profileComponent(): ProfileComponent
    fun favoriteComponent(): FavoriteComponent

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }
}