package com.awesomeapp.eventsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.eventsync.Viewmodel716_1
import com.awesomeapp.eventsync.Activity716_2
import com.awesomeapp.eventsync.Activity716_3
import com.awesomeapp.eventsync.Fragment716_4
import com.awesomeapp.eventsync.Repository716_5
import com.awesomeapp.contactsync.Api688_6
import com.awesomeapp.weathernetwork.Api676_6
import com.awesomeapp.cartsync.Api692_6
import com.awesomeapp.medianetwork.Api684_6
import com.awesomeapp.commentsync.Api696_6
import com.awesomeapp.podcastnetwork.Api680_6
import com.awesomeapp.eventsync.Api716_6

@Module
@InstallIn(SingletonComponent::class)
object Module_716 {
    @Provides
    @Singleton
    fun provideRepository716_5(
        api0: Api688_6 = Api688_6(),
        api1: Api676_6 = Api676_6(),
        api2: Api692_6 = Api692_6(),
        api3: Api684_6 = Api684_6(),
        api4: Api696_6 = Api696_6(),
        api5: Api680_6 = Api680_6()
    ): Repository716_5 {
        return Repository716_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi716_6(): Api716_6 {
        return Api716_6()
    }
}