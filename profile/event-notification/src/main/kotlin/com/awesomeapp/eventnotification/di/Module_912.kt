package com.awesomeapp.eventnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.eventnotification.Viewmodel912_1
import com.awesomeapp.eventnotification.Activity912_2
import com.awesomeapp.eventnotification.Activity912_3
import com.awesomeapp.eventnotification.Fragment912_4
import com.awesomeapp.eventnotification.Repository912_5
import com.awesomeapp.mediamessage.Api880_6
import com.awesomeapp.networknotification.Api896_6
import com.awesomeapp.contactnotification.Api884_6
import com.awesomeapp.commentnotification.Api892_6
import com.awesomeapp.messagenotification.Api900_6
import com.awesomeapp.eventnotification.Api912_6

@Module
@InstallIn(SingletonComponent::class)
object Module_912 {
    @Provides
    @Singleton
    fun provideRepository912_5(
        api0: Api880_6 = Api880_6(),
        api1: Api896_6 = Api896_6(),
        api2: Api884_6 = Api884_6(),
        api3: Api892_6 = Api892_6(),
        api4: Api900_6 = Api900_6()
    ): Repository912_5 {
        return Repository912_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi912_6(): Api912_6 {
        return Api912_6()
    }
}