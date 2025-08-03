package com.awesomeapp.mapsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.mapsync.Viewmodel724_1
import com.awesomeapp.mapsync.Activity724_2
import com.awesomeapp.mapsync.Activity724_3
import com.awesomeapp.mapsync.Fragment724_4
import com.awesomeapp.mapsync.Repository724_5
import com.awesomeapp.commentsync.Api696_6
import com.awesomeapp.weathernetwork.Api676_6
import com.awesomeapp.networksync.Api700_6
import com.awesomeapp.mapsync.Api724_6

@Module
@InstallIn(SingletonComponent::class)
object Module_724 {
    @Provides
    @Singleton
    fun provideRepository724_5(
        api0: Api696_6 = Api696_6(),
        api1: Api676_6 = Api676_6(),
        api2: Api700_6 = Api700_6()
    ): Repository724_5 {
        return Repository724_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi724_6(): Api724_6 {
        return Api724_6()
    }
}