package com.pogreb.test_task_effective_mobile.feature.courses.di

import com.pogreb.test_task_effective_mobile.core.database.AppDatabase
import com.pogreb.test_task_effective_mobile.feature.courses.presentation.ui.CoursesFragment
import dagger.Component
import retrofit2.Retrofit
import javax.inject.Inject

@Component(
    modules = [
        CoursesModule::class,
    ],
    dependencies = [
        CoursesComponent.Dependencies::class
    ]
)
interface CoursesComponent {
    fun inject(target: CoursesFragment)

    @Component.Builder
    interface Builder {
        fun dependencies(dependencies: Dependencies): Builder

        fun build(): CoursesComponent
    }

    class Dependencies @Inject constructor(
        val retrofit: Retrofit,
        val database: AppDatabase,
    )
}