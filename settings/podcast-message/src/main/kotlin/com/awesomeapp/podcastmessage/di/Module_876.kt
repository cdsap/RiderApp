package com.awesomeapp.podcastmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.podcastmessage.Viewmodel876_1
import com.awesomeapp.podcastmessage.Activity876_2
import com.awesomeapp.podcastmessage.Activity876_3
import com.awesomeapp.podcastmessage.Fragment876_4
import com.awesomeapp.podcastmessage.Repository876_5
import com.awesomeapp.alarmmessage.Api864_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.metricmessage.Api860_6
import com.awesomeapp.analyticsmessage.Api856_6
import com.awesomeapp.podcastmessage.Api876_6

@Module
@InstallIn(SingletonComponent::class)
object Module_876 {
    @Provides
    @Singleton
    fun provideRepository876_5(
        api0: Api864_6 = Api864_6(),
        api1: Api868_6 = Api868_6(),
        api2: Api860_6 = Api860_6(),
        api3: Api856_6 = Api856_6()
    ): Repository876_5 {
        return Repository876_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi876_6(): Api876_6 {
        return Api876_6()
    }
}