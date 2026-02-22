package com.pogreb.test_task_effective_mobile.feature.courses.di

import androidx.lifecycle.ViewModelProvider
import com.pogreb.test_task_effective_mobile.core.database.AppDatabase
import com.pogreb.test_task_effective_mobile.core.database.dao.CourseDao
import com.pogreb.test_task_effective_mobile.feature.courses.data.datasource.CoursesApi
import com.pogreb.test_task_effective_mobile.feature.courses.data.datasource.LocalCourseDataSource
import com.pogreb.test_task_effective_mobile.feature.courses.data.datasource.RemoteCoursesDataSource
import com.pogreb.test_task_effective_mobile.feature.courses.data.repository.CoursesRepositoryImpl
import com.pogreb.test_task_effective_mobile.feature.courses.domain.repository.CoursesRepository
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.viewmodel.CoursesViewModelFactory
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