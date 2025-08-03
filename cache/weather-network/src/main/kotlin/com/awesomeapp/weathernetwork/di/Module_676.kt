package com.awesomeapp.weathernetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.weathernetwork.Viewmodel676_1
import com.awesomeapp.weathernetwork.Activity676_2
import com.awesomeapp.weathernetwork.Activity676_3
import com.awesomeapp.weathernetwork.Fragment676_4
import com.awesomeapp.weathernetwork.Repository676_5
import com.awesomeapp.syncnetwork.Api652_6
import com.awesomeapp.analyticsnetwork.Api660_6
import com.awesomeapp.alarmnetwork.Api668_6
import com.awesomeapp.metricnetwork.Api664_6
import com.awesomeapp.notenetwork.Api672_6
import com.awesomeapp.notificationnetwork.Api656_6
import com.awesomeapp.weathernetwork.Api676_6

@Module
@InstallIn(SingletonComponent::class)
object Module_676 {
    @Provides
    @Singleton
    fun provideRepository676_5(
        api0: Api652_6 = Api652_6(),
        api1: Api660_6 = Api660_6(),
        api2: Api668_6 = Api668_6(),
        api3: Api664_6 = Api664_6(),
        api4: Api672_6 = Api672_6(),
        api5: Api656_6 = Api656_6()
    ): Repository676_5 {
        return Repository676_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi676_6(): Api676_6 {
        return Api676_6()
    }
}