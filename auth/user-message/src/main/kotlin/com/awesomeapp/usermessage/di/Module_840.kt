package com.awesomeapp.usermessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.usermessage.Viewmodel840_1
import com.awesomeapp.usermessage.Activity840_2
import com.awesomeapp.usermessage.Activity840_3
import com.awesomeapp.usermessage.Fragment840_4
import com.awesomeapp.usermessage.Repository840_5
import com.awesomeapp.reportgroup.Api808_6
import com.awesomeapp.timergroup.Api816_6
import com.awesomeapp.forecastgroup.Api824_6
import com.awesomeapp.usermessage.Api840_6

@Module
@InstallIn(SingletonComponent::class)
object Module_840 {
    @Provides
    @Singleton
    fun provideRepository840_5(
        api0: Api808_6 = Api808_6(),
        api1: Api816_6 = Api816_6(),
        api2: Api824_6 = Api824_6()
    ): Repository840_5 {
        return Repository840_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi840_6(): Api840_6 {
        return Api840_6()
    }
}