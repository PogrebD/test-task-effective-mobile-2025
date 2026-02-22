package com.pogreb.test_task_effective_mobile.feature.favorites.di

import com.pogreb.test_task_effective_mobile.core.database.AppDatabase
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.ui.FavoriteFragment
import dagger.Component
import retrofit2.Retrofit
import javax.inject.Inject

@Component(
    modules = [
        FavoriteModule::class,
    ],
    dependencies = [
        FavoriteComponent.Dependencies::class
    ]
)
interface FavoriteComponent {
    fun inject(target: FavoriteFragment)

    @Component.Builder
    interface Builder {
        fun dependencies(dependencies: Dependencies): Builder

        fun build(): FavoriteComponent
    }

    class Dependencies @Inject constructor(
        val retrofit: Retrofit,
        val database: AppDatabase,
    )
}