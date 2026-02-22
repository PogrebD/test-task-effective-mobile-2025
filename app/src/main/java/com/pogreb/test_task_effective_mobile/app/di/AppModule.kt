package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.test_task_effective_mobile.core.di.CoreModule
import com.pogreb.test_task_effective_mobile.core.network.NetworkModule
import dagger.Module

@Module(
    includes = [
        CoreModule::class,
        FeatureModule::class,
        NavigationModule::class,
    ]
)
interface AppModule