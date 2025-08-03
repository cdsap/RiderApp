package com.awesomeapp.listprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listprofile.Viewmodel380_1
import com.awesomeapp.listprofile.Activity380_2
import com.awesomeapp.listprofile.Activity380_3
import com.awesomeapp.listprofile.Fragment380_4
import com.awesomeapp.listprofile.Repository380_5
import com.awesomeapp.groupprofile.Api360_6
import com.awesomeapp.logprofile.Api368_6
import com.awesomeapp.accountprofile.Api364_6
import com.awesomeapp.feedprofile.Api352_6
import com.awesomeapp.locationprofile.Api356_6
import com.awesomeapp.listprofile.Api380_6

@Module
@InstallIn(SingletonComponent::class)
object Module_380 {
    @Provides
    @Singleton
    fun provideRepository380_5(
        api0: Api360_6 = Api360_6(),
        api1: Api368_6 = Api368_6(),
        api2: Api364_6 = Api364_6(),
        api3: Api352_6 = Api352_6(),
        api4: Api356_6 = Api356_6()
    ): Repository380_5 {
        return Repository380_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi380_6(): Api380_6 {
        return Api380_6()
    }
}