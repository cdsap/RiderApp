package com.awesomeapp.mapnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.mapnotification.Viewmodel920_1
import com.awesomeapp.mapnotification.Activity920_2
import com.awesomeapp.mapnotification.Activity920_3
import com.awesomeapp.mapnotification.Fragment920_4
import com.awesomeapp.mapnotification.Repository920_5
import com.awesomeapp.networknotification.Api896_6
import com.awesomeapp.podcastmessage.Api876_6
import com.awesomeapp.mediamessage.Api880_6
import com.awesomeapp.mapnotification.Api920_6

@Module
@InstallIn(SingletonComponent::class)
object Module_920 {
    @Provides
    @Singleton
    fun provideRepository920_5(
        api0: Api896_6 = Api896_6(),
        api1: Api876_6 = Api876_6(),
        api2: Api880_6 = Api880_6()
    ): Repository920_5 {
        return Repository920_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi920_6(): Api920_6 {
        return Api920_6()
    }
}