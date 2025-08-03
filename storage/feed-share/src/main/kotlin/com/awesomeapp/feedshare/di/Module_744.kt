package com.awesomeapp.feedshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedshare.Viewmodel744_1
import com.awesomeapp.feedshare.Activity744_2
import com.awesomeapp.feedshare.Activity744_3
import com.awesomeapp.feedshare.Fragment744_4
import com.awesomeapp.feedshare.Repository744_5
import com.awesomeapp.eventsync.Api716_6
import com.awesomeapp.mapsync.Api724_6
import com.awesomeapp.statussync.Api712_6
import com.awesomeapp.documentsync.Api720_6
import com.awesomeapp.feedshare.Api744_6

@Module
@InstallIn(SingletonComponent::class)
object Module_744 {
    @Provides
    @Singleton
    fun provideRepository744_5(
        api0: Api716_6 = Api716_6(),
        api1: Api724_6 = Api724_6(),
        api2: Api712_6 = Api712_6(),
        api3: Api720_6 = Api720_6()
    ): Repository744_5 {
        return Repository744_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi744_6(): Api744_6 {
        return Api744_6()
    }
}