package com.awesomeapp.locationshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.locationshare.Viewmodel748_1
import com.awesomeapp.locationshare.Activity748_2
import com.awesomeapp.locationshare.Activity748_3
import com.awesomeapp.locationshare.Fragment748_4
import com.awesomeapp.locationshare.Repository748_5
import com.awesomeapp.statussync.Api712_6
import com.awesomeapp.eventsync.Api716_6
import com.awesomeapp.sessionsync.Api708_6
import com.awesomeapp.locationshare.Api748_6

@Module
@InstallIn(SingletonComponent::class)
object Module_748 {
    @Provides
    @Singleton
    fun provideRepository748_5(
        api0: Api712_6 = Api712_6(),
        api1: Api716_6 = Api716_6(),
        api2: Api708_6 = Api708_6()
    ): Repository748_5 {
        return Repository748_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi748_6(): Api748_6 {
        return Api748_6()
    }
}