package com.awesomeapp.messagenotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.messagenotification.Viewmodel900_1
import com.awesomeapp.messagenotification.Activity900_2
import com.awesomeapp.messagenotification.Activity900_3
import com.awesomeapp.messagenotification.Fragment900_4
import com.awesomeapp.messagenotification.Repository900_5
import com.awesomeapp.alarmmessage.Api864_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.metricmessage.Api860_6
import com.awesomeapp.messagenotification.Api900_6

@Module
@InstallIn(SingletonComponent::class)
object Module_900 {
    @Provides
    @Singleton
    fun provideRepository900_5(
        api0: Api864_6 = Api864_6(),
        api1: Api868_6 = Api868_6(),
        api2: Api860_6 = Api860_6()
    ): Repository900_5 {
        return Repository900_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi900_6(): Api900_6 {
        return Api900_6()
    }
}