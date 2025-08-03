package com.awesomeapp.medianetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.medianetwork.Viewmodel684_1
import com.awesomeapp.medianetwork.Activity684_2
import com.awesomeapp.medianetwork.Activity684_3
import com.awesomeapp.medianetwork.Fragment684_4
import com.awesomeapp.medianetwork.Repository684_5
import com.awesomeapp.metricnetwork.Api664_6
import com.awesomeapp.notenetwork.Api672_6
import com.awesomeapp.analyticsnetwork.Api660_6
import com.awesomeapp.notificationnetwork.Api656_6
import com.awesomeapp.medianetwork.Api684_6

@Module
@InstallIn(SingletonComponent::class)
object Module_684 {
    @Provides
    @Singleton
    fun provideRepository684_5(
        api0: Api664_6 = Api664_6(),
        api1: Api672_6 = Api672_6(),
        api2: Api660_6 = Api660_6(),
        api3: Api656_6 = Api656_6()
    ): Repository684_5 {
        return Repository684_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi684_6(): Api684_6 {
        return Api684_6()
    }
}