package com.awesomeapp.contactnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.contactnotification.Viewmodel884_1
import com.awesomeapp.contactnotification.Activity884_2
import com.awesomeapp.contactnotification.Activity884_3
import com.awesomeapp.contactnotification.Fragment884_4
import com.awesomeapp.contactnotification.Repository884_5
import com.awesomeapp.alarmmessage.Api864_6
import com.awesomeapp.metricmessage.Api860_6
import com.awesomeapp.analyticsmessage.Api856_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.contactnotification.Api884_6

@Module
@InstallIn(SingletonComponent::class)
object Module_884 {
    @Provides
    @Singleton
    fun provideRepository884_5(
        api0: Api864_6 = Api864_6(),
        api1: Api860_6 = Api860_6(),
        api2: Api856_6 = Api856_6(),
        api3: Api868_6 = Api868_6()
    ): Repository884_5 {
        return Repository884_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi884_6(): Api884_6 {
        return Api884_6()
    }
}