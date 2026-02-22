package com.pogreb.core.di

import com.pogreb.core.database.DatabaseModule
import com.pogreb.core.network.NetworkModule
import dagger.Module

@Module(
    includes = [
        NetworkModule::class,
        DatabaseModule::class,
    ]
)
interface CoreModule