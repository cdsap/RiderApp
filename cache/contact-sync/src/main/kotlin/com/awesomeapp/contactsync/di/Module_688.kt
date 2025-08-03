package com.awesomeapp.contactsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.contactsync.Viewmodel688_1
import com.awesomeapp.contactsync.Activity688_2
import com.awesomeapp.contactsync.Activity688_3
import com.awesomeapp.contactsync.Fragment688_4
import com.awesomeapp.contactsync.Repository688_5
import com.awesomeapp.alarmnetwork.Api668_6
import com.awesomeapp.metricnetwork.Api664_6
import com.awesomeapp.contactsync.Api688_6

@Module
@InstallIn(SingletonComponent::class)
object Module_688 {
    @Provides
    @Singleton
    fun provideRepository688_5(
        api0: Api668_6 = Api668_6(),
        api1: Api664_6 = Api664_6()
    ): Repository688_5 {
        return Repository688_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi688_6(): Api688_6 {
        return Api688_6()
    }
}