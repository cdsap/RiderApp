package com.awesomeapp.commentnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.commentnotification.Viewmodel892_1
import com.awesomeapp.commentnotification.Activity892_2
import com.awesomeapp.commentnotification.Activity892_3
import com.awesomeapp.commentnotification.Fragment892_4
import com.awesomeapp.commentnotification.Repository892_5
import com.awesomeapp.weathermessage.Api872_6
import com.awesomeapp.notificationmessage.Api852_6
import com.awesomeapp.metricmessage.Api860_6
import com.awesomeapp.analyticsmessage.Api856_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.alarmmessage.Api864_6
import com.awesomeapp.commentnotification.Api892_6

@Module
@InstallIn(SingletonComponent::class)
object Module_892 {
    @Provides
    @Singleton
    fun provideRepository892_5(
        api0: Api872_6 = Api872_6(),
        api1: Api852_6 = Api852_6(),
        api2: Api860_6 = Api860_6(),
        api3: Api856_6 = Api856_6(),
        api4: Api868_6 = Api868_6(),
        api5: Api864_6 = Api864_6()
    ): Repository892_5 {
        return Repository892_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi892_6(): Api892_6 {
        return Api892_6()
    }
}