package com.pogreb.test_task_effective_mobile.core.database

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
interface DatabaseModule {

    companion object {

        @Singleton
        @Provides
        fun provideAppDatabase(
            context: Context
        ): AppDatabase = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "courses_database"
        ).fallbackToDestructiveMigration(true).build()
    }
}