package com.pogreb.test_task_effective_mobile.core.di

import com.pogreb.test_task_effective_mobile.core.database.DatabaseModule
import com.pogreb.test_task_effective_mobile.core.network.NetworkModule
import dagger.Module

@Module(
    includes = [
        NetworkModule::class,
        DatabaseModule::class,
    ]
)
interface CoreModule