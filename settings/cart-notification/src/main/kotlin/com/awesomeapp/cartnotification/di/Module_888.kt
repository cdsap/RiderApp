package com.awesomeapp.cartnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.cartnotification.Viewmodel888_1
import com.awesomeapp.cartnotification.Activity888_2
import com.awesomeapp.cartnotification.Activity888_3
import com.awesomeapp.cartnotification.Fragment888_4
import com.awesomeapp.cartnotification.Repository888_5
import com.awesomeapp.analyticsmessage.Api856_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.alarmmessage.Api864_6
import com.awesomeapp.notificationmessage.Api852_6
import com.awesomeapp.weathermessage.Api872_6
import com.awesomeapp.cartnotification.Api888_6

@Module
@InstallIn(SingletonComponent::class)
object Module_888 {
    @Provides
    @Singleton
    fun provideRepository888_5(
        api0: Api856_6 = Api856_6(),
        api1: Api868_6 = Api868_6(),
        api2: Api864_6 = Api864_6(),
        api3: Api852_6 = Api852_6(),
        api4: Api872_6 = Api872_6()
    ): Repository888_5 {
        return Repository888_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi888_6(): Api888_6 {
        return Api888_6()
    }
}