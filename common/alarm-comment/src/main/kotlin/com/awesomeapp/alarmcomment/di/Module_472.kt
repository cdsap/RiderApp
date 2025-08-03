package com.awesomeapp.alarmcomment.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.alarmcomment.Viewmodel472_1
import com.awesomeapp.alarmcomment.Activity472_2
import com.awesomeapp.alarmcomment.Activity472_3
import com.awesomeapp.alarmcomment.Fragment472_4
import com.awesomeapp.alarmcomment.Repository472_5
import com.awesomeapp.logincomment.Api444_6
import com.awesomeapp.forecastfeed.Api432_6
import com.awesomeapp.todofeed.Api428_6
import com.awesomeapp.usercomment.Api448_6
import com.awesomeapp.videofeed.Api436_6
import com.awesomeapp.audiofeed.Api440_6
import com.awesomeapp.alarmcomment.Api472_6

@Module
@InstallIn(SingletonComponent::class)
object Module_472 {
    @Provides
    @Singleton
    fun provideRepository472_5(
        api0: Api444_6 = Api444_6(),
        api1: Api432_6 = Api432_6(),
        api2: Api428_6 = Api428_6(),
        api3: Api448_6 = Api448_6(),
        api4: Api436_6 = Api436_6(),
        api5: Api440_6 = Api440_6()
    ): Repository472_5 {
        return Repository472_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi472_6(): Api472_6 {
        return Api472_6()
    }
}