package com.awesomeapp.messagesync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.messagesync.Viewmodel704_1
import com.awesomeapp.messagesync.Activity704_2
import com.awesomeapp.messagesync.Activity704_3
import com.awesomeapp.messagesync.Fragment704_4
import com.awesomeapp.messagesync.Repository704_5
import com.awesomeapp.contactsync.Api688_6
import com.awesomeapp.podcastnetwork.Api680_6
import com.awesomeapp.cartsync.Api692_6
import com.awesomeapp.commentsync.Api696_6
import com.awesomeapp.weathernetwork.Api676_6
import com.awesomeapp.messagesync.Api704_6

@Module
@InstallIn(SingletonComponent::class)
object Module_704 {
    @Provides
    @Singleton
    fun provideRepository704_5(
        api0: Api688_6 = Api688_6(),
        api1: Api680_6 = Api680_6(),
        api2: Api692_6 = Api692_6(),
        api3: Api696_6 = Api696_6(),
        api4: Api676_6 = Api676_6()
    ): Repository704_5 {
        return Repository704_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi704_6(): Api704_6 {
        return Api704_6()
    }
}