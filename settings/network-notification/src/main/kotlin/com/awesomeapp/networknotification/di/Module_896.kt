package com.awesomeapp.networknotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.networknotification.Viewmodel896_1
import com.awesomeapp.networknotification.Activity896_2
import com.awesomeapp.networknotification.Activity896_3
import com.awesomeapp.networknotification.Fragment896_4
import com.awesomeapp.networknotification.Repository896_5
import com.awesomeapp.alarmmessage.Api864_6
import com.awesomeapp.metricmessage.Api860_6
import com.awesomeapp.weathermessage.Api872_6
import com.awesomeapp.networknotification.Api896_6

@Module
@InstallIn(SingletonComponent::class)
object Module_896 {
    @Provides
    @Singleton
    fun provideRepository896_5(
        api0: Api864_6 = Api864_6(),
        api1: Api860_6 = Api860_6(),
        api2: Api872_6 = Api872_6()
    ): Repository896_5 {
        return Repository896_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi896_6(): Api896_6 {
        return Api896_6()
    }
}