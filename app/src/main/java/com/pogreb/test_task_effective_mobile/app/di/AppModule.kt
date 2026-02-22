package com.pogreb.test_task_effective_mobile.app.di

import com.pogreb.core.di.CoreModule
import dagger.Module

@Module(
    includes = [
        CoreModule::class,
        FeatureModule::class,
        NavigationModule::class,
    ]
)
interface AppModule