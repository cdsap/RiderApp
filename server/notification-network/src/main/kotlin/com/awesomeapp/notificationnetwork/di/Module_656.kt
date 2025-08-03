package com.awesomeapp.notificationnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.notificationnetwork.Viewmodel656_1
import com.awesomeapp.notificationnetwork.Activity656_2
import com.awesomeapp.notificationnetwork.Activity656_3
import com.awesomeapp.notificationnetwork.Fragment656_4
import com.awesomeapp.notificationnetwork.Repository656_5
import com.awesomeapp.forecastlocation.Api628_6
import com.awesomeapp.videolocation.Api632_6
import com.awesomeapp.usernetwork.Api644_6
import com.awesomeapp.postnetwork.Api648_6
import com.awesomeapp.loginnetwork.Api640_6
import com.awesomeapp.notificationnetwork.Api656_6

@Module
@InstallIn(SingletonComponent::class)
object Module_656 {
    @Provides
    @Singleton
    fun provideRepository656_5(
        api0: Api628_6 = Api628_6(),
        api1: Api632_6 = Api632_6(),
        api2: Api644_6 = Api644_6(),
        api3: Api648_6 = Api648_6(),
        api4: Api640_6 = Api640_6()
    ): Repository656_5 {
        return Repository656_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi656_6(): Api656_6 {
        return Api656_6()
    }
}