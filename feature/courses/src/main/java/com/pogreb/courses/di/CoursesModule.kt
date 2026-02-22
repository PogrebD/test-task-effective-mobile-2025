package com.pogreb.courses.di

import androidx.lifecycle.ViewModelProvider
import com.pogreb.core.database.AppDatabase
import com.pogreb.core.database.dao.CourseDao
import com.pogreb.courses.data.datasource.CoursesApi
import com.pogreb.courses.data.datasource.LocalCourseDataSource
import com.pogreb.courses.data.datasource.RemoteCoursesDataSource
import com.pogreb.courses.data.repository.CoursesRepositoryImpl
import com.pogreb.courses.domain.repository.CoursesRepository
import com.pogreb.courses.presentation.viewmodel.CoursesViewModelFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
interface CoursesModule {
    companion object {

        @Provides
        fun provideCoursesApi(retrofit: Retrofit) =
            retrofit.create(CoursesApi::class.java)

        @Provides
        fun provideRemoteCoursesDataSource(api: CoursesApi): RemoteCoursesDataSource =
            RemoteCoursesDataSource(api)

        @Provides
        fun provideCoursesDao(dataBase: AppDatabase): CourseDao =
            dataBase.courseDao()

        @Provides
        fun provideLocalStudentsListDataSource(dao: CourseDao): LocalCourseDataSource =
            LocalCourseDataSource(dao)

    }

    @Binds
    fun bindViewModelFactory(factory: CoursesViewModelFactory): ViewModelProvider.Factory

    @Binds
    fun bindCoursesRepository(impl: CoursesRepositoryImpl): CoursesRepository
}