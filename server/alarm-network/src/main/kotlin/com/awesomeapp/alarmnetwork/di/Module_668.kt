package com.awesomeapp.alarmnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.alarmnetwork.Viewmodel668_1
import com.awesomeapp.alarmnetwork.Activity668_2
import com.awesomeapp.alarmnetwork.Activity668_3
import com.awesomeapp.alarmnetwork.Fragment668_4
import com.awesomeapp.alarmnetwork.Repository668_5
import com.awesomeapp.videolocation.Api632_6
import com.awesomeapp.loginnetwork.Api640_6
import com.awesomeapp.alarmnetwork.Api668_6

@Module
@InstallIn(SingletonComponent::class)
object Module_668 {
    @Provides
    @Singleton
    fun provideRepository668_5(
        api0: Api632_6 = Api632_6(),
        api1: Api640_6 = Api640_6()
    ): Repository668_5 {
        return Repository668_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi668_6(): Api668_6 {
        return Api668_6()
    }
}