package com.awesomeapp.sessionsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.sessionsync.Viewmodel708_1
import com.awesomeapp.sessionsync.Activity708_2
import com.awesomeapp.sessionsync.Activity708_3
import com.awesomeapp.sessionsync.Fragment708_4
import com.awesomeapp.sessionsync.Repository708_5
import com.awesomeapp.weathernetwork.Api676_6
import com.awesomeapp.networksync.Api700_6
import com.awesomeapp.podcastnetwork.Api680_6
import com.awesomeapp.medianetwork.Api684_6
import com.awesomeapp.commentsync.Api696_6
import com.awesomeapp.cartsync.Api692_6
import com.awesomeapp.contactsync.Api688_6
import com.awesomeapp.sessionsync.Api708_6

@Module
@InstallIn(SingletonComponent::class)
object Module_708 {
    @Provides
    @Singleton
    fun provideRepository708_5(
        api0: Api676_6 = Api676_6(),
        api1: Api700_6 = Api700_6(),
        api2: Api680_6 = Api680_6(),
        api3: Api684_6 = Api684_6(),
        api4: Api696_6 = Api696_6(),
        api5: Api692_6 = Api692_6(),
        api6: Api688_6 = Api688_6()
    ): Repository708_5 {
        return Repository708_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi708_6(): Api708_6 {
        return Api708_6()
    }
}