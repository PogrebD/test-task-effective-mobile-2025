package com.pogreb.test_task_effective_mobile.feature.favorites.di

import androidx.lifecycle.ViewModelProvider
import com.pogreb.test_task_effective_mobile.core.database.AppDatabase
import com.pogreb.test_task_effective_mobile.core.database.dao.FavoriteCourseDao
import com.pogreb.test_task_effective_mobile.feature.favorites.data.datasource.LocalFavoriteDataSource
import com.pogreb.test_task_effective_mobile.feature.favorites.data.repository.FavoriteRepositoryImpl
import com.pogreb.test_task_effective_mobile.feature.favorites.domain.repository.FavoriteRepository
import com.pogreb.test_task_effective_mobile.feature.favorites.presentation.viewmodel.FavoriteViewModelFactory
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
interface FavoriteModule {
    companion object {
        @Provides
        fun provideFavoriteCourseDao(dataBase: AppDatabase): FavoriteCourseDao =
            dataBase.favoriteCourseDao()

        @Provides
        fun provideLocalFavoriteCourseDataSource(dao: FavoriteCourseDao): LocalFavoriteDataSource =
            LocalFavoriteDataSource(dao)
    }

    @Binds
    fun bindViewModelFactory(factory: FavoriteViewModelFactory): ViewModelProvider.Factory

    @Binds
    fun bindFavoriteRepository(impl: FavoriteRepositoryImpl): FavoriteRepository
}