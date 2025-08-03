package com.awesomeapp.videolocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.videolocation.Viewmodel632_1
import com.awesomeapp.videolocation.Activity632_2
import com.awesomeapp.videolocation.Activity632_3
import com.awesomeapp.videolocation.Fragment632_4
import com.awesomeapp.videolocation.Repository632_5
import com.awesomeapp.timerlocation.Api620_6
import com.awesomeapp.tasklocation.Api616_6
import com.awesomeapp.reportlocation.Api612_6
import com.awesomeapp.sharelocation.Api604_6
import com.awesomeapp.videolocation.Api632_6

@Module
@InstallIn(SingletonComponent::class)
object Module_632 {
    @Provides
    @Singleton
    fun provideRepository632_5(
        api0: Api620_6 = Api620_6(),
        api1: Api616_6 = Api616_6(),
        api2: Api612_6 = Api612_6(),
        api3: Api604_6 = Api604_6()
    ): Repository632_5 {
        return Repository632_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi632_6(): Api632_6 {
        return Api632_6()
    }
}