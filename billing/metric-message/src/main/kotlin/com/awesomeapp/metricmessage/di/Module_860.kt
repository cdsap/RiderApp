package com.awesomeapp.metricmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.metricmessage.Viewmodel860_1
import com.awesomeapp.metricmessage.Activity860_2
import com.awesomeapp.metricmessage.Activity860_3
import com.awesomeapp.metricmessage.Fragment860_4
import com.awesomeapp.metricmessage.Repository860_5
import com.awesomeapp.audiogroup.Api832_6
import com.awesomeapp.loginmessage.Api836_6
import com.awesomeapp.syncmessage.Api848_6
import com.awesomeapp.videogroup.Api828_6
import com.awesomeapp.metricmessage.Api860_6

@Module
@InstallIn(SingletonComponent::class)
object Module_860 {
    @Provides
    @Singleton
    fun provideRepository860_5(
        api0: Api832_6 = Api832_6(),
        api1: Api836_6 = Api836_6(),
        api2: Api848_6 = Api848_6(),
        api3: Api828_6 = Api828_6()
    ): Repository860_5 {
        return Repository860_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi860_6(): Api860_6 {
        return Api860_6()
    }
}