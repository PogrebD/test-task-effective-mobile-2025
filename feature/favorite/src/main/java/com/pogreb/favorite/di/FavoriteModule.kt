package com.pogreb.favorite.di

import androidx.lifecycle.ViewModelProvider
import com.pogreb.core.database.AppDatabase
import com.pogreb.core.database.dao.FavoriteCourseDao
import com.pogreb.favorite.data.datasource.LocalFavoriteDataSource
import com.pogreb.favorite.data.repository.FavoriteRepositoryImpl
import com.pogreb.favorite.domain.repository.FavoriteRepository
import com.pogreb.favorite.presentation.viewmodel.FavoriteViewModelFactory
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