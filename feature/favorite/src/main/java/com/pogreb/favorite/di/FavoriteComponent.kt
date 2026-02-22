package com.pogreb.favorite.di

import com.pogreb.core.database.AppDatabase
import com.pogreb.favorite.presentation.ui.FavoriteFragment
import dagger.Component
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
        val database: AppDatabase,
    )
}