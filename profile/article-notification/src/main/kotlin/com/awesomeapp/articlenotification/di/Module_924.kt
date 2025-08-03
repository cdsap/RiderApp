package com.awesomeapp.articlenotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.articlenotification.Viewmodel924_1
import com.awesomeapp.articlenotification.Activity924_2
import com.awesomeapp.articlenotification.Activity924_3
import com.awesomeapp.articlenotification.Fragment924_4
import com.awesomeapp.articlenotification.Repository924_5
import com.awesomeapp.podcastmessage.Api876_6
import com.awesomeapp.commentnotification.Api892_6
import com.awesomeapp.networknotification.Api896_6
import com.awesomeapp.contactnotification.Api884_6
import com.awesomeapp.messagenotification.Api900_6
import com.awesomeapp.cartnotification.Api888_6
import com.awesomeapp.articlenotification.Api924_6

@Module
@InstallIn(SingletonComponent::class)
object Module_924 {
    @Provides
    @Singleton
    fun provideRepository924_5(
        api0: Api876_6 = Api876_6(),
        api1: Api892_6 = Api892_6(),
        api2: Api896_6 = Api896_6(),
        api3: Api884_6 = Api884_6(),
        api4: Api900_6 = Api900_6(),
        api5: Api888_6 = Api888_6()
    ): Repository924_5 {
        return Repository924_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi924_6(): Api924_6 {
        return Api924_6()
    }
}