package com.awesomeapp.podcastnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.podcastnetwork.Viewmodel680_1
import com.awesomeapp.podcastnetwork.Activity680_2
import com.awesomeapp.podcastnetwork.Activity680_3
import com.awesomeapp.podcastnetwork.Fragment680_4
import com.awesomeapp.podcastnetwork.Repository680_5
import com.awesomeapp.notificationnetwork.Api656_6
import com.awesomeapp.alarmnetwork.Api668_6
import com.awesomeapp.notenetwork.Api672_6
import com.awesomeapp.analyticsnetwork.Api660_6
import com.awesomeapp.metricnetwork.Api664_6
import com.awesomeapp.syncnetwork.Api652_6
import com.awesomeapp.podcastnetwork.Api680_6

@Module
@InstallIn(SingletonComponent::class)
object Module_680 {
    @Provides
    @Singleton
    fun provideRepository680_5(
        api0: Api656_6 = Api656_6(),
        api1: Api668_6 = Api668_6(),
        api2: Api672_6 = Api672_6(),
        api3: Api660_6 = Api660_6(),
        api4: Api664_6 = Api664_6(),
        api5: Api652_6 = Api652_6()
    ): Repository680_5 {
        return Repository680_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi680_6(): Api680_6 {
        return Api680_6()
    }
}