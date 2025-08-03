package com.awesomeapp.documentsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.documentsync.Viewmodel720_1
import com.awesomeapp.documentsync.Activity720_2
import com.awesomeapp.documentsync.Activity720_3
import com.awesomeapp.documentsync.Fragment720_4
import com.awesomeapp.documentsync.Repository720_5
import com.awesomeapp.medianetwork.Api684_6
import com.awesomeapp.podcastnetwork.Api680_6
import com.awesomeapp.weathernetwork.Api676_6
import com.awesomeapp.commentsync.Api696_6
import com.awesomeapp.cartsync.Api692_6
import com.awesomeapp.contactsync.Api688_6
import com.awesomeapp.documentsync.Api720_6

@Module
@InstallIn(SingletonComponent::class)
object Module_720 {
    @Provides
    @Singleton
    fun provideRepository720_5(
        api0: Api684_6 = Api684_6(),
        api1: Api680_6 = Api680_6(),
        api2: Api676_6 = Api676_6(),
        api3: Api696_6 = Api696_6(),
        api4: Api692_6 = Api692_6(),
        api5: Api688_6 = Api688_6()
    ): Repository720_5 {
        return Repository720_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi720_6(): Api720_6 {
        return Api720_6()
    }
}