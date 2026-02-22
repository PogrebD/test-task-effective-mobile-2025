package com.pogreb.test_task_effective_mobile.app.di

import android.content.Context
import com.pogreb.authorization.di.AuthorizationComponent
import com.pogreb.courses.di.CoursesComponent
import com.pogreb.favorite.di.FavoriteComponent
import com.pogreb.profile.di.ProfileComponent
import com.pogreb.test_task_effective_mobile.app.ui.MainActivity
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