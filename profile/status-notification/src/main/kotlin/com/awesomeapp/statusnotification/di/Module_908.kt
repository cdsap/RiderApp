package com.awesomeapp.statusnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.statusnotification.Viewmodel908_1
import com.awesomeapp.statusnotification.Activity908_2
import com.awesomeapp.statusnotification.Activity908_3
import com.awesomeapp.statusnotification.Fragment908_4
import com.awesomeapp.statusnotification.Repository908_5
import com.awesomeapp.networknotification.Api896_6
import com.awesomeapp.mediamessage.Api880_6
import com.awesomeapp.podcastmessage.Api876_6
import com.awesomeapp.contactnotification.Api884_6
import com.awesomeapp.messagenotification.Api900_6
import com.awesomeapp.cartnotification.Api888_6
import com.awesomeapp.statusnotification.Api908_6

@Module
@InstallIn(SingletonComponent::class)
object Module_908 {
    @Provides
    @Singleton
    fun provideRepository908_5(
        api0: Api896_6 = Api896_6(),
        api1: Api880_6 = Api880_6(),
        api2: Api876_6 = Api876_6(),
        api3: Api884_6 = Api884_6(),
        api4: Api900_6 = Api900_6(),
        api5: Api888_6 = Api888_6()
    ): Repository908_5 {
        return Repository908_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi908_6(): Api908_6 {
        return Api908_6()
    }
}