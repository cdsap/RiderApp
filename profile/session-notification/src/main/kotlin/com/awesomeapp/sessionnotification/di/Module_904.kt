package com.awesomeapp.sessionnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.sessionnotification.Viewmodel904_1
import com.awesomeapp.sessionnotification.Activity904_2
import com.awesomeapp.sessionnotification.Activity904_3
import com.awesomeapp.sessionnotification.Fragment904_4
import com.awesomeapp.sessionnotification.Repository904_5
import com.awesomeapp.networknotification.Api896_6
import com.awesomeapp.cartnotification.Api888_6
import com.awesomeapp.commentnotification.Api892_6
import com.awesomeapp.messagenotification.Api900_6
import com.awesomeapp.contactnotification.Api884_6
import com.awesomeapp.sessionnotification.Api904_6

@Module
@InstallIn(SingletonComponent::class)
object Module_904 {
    @Provides
    @Singleton
    fun provideRepository904_5(
        api0: Api896_6 = Api896_6(),
        api1: Api888_6 = Api888_6(),
        api2: Api892_6 = Api892_6(),
        api3: Api900_6 = Api900_6(),
        api4: Api884_6 = Api884_6()
    ): Repository904_5 {
        return Repository904_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi904_6(): Api904_6 {
        return Api904_6()
    }
}