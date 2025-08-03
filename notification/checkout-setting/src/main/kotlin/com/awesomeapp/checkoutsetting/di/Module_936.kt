package com.awesomeapp.checkoutsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.checkoutsetting.Viewmodel936_1
import com.awesomeapp.checkoutsetting.Activity936_2
import com.awesomeapp.checkoutsetting.Activity936_3
import com.awesomeapp.checkoutsetting.Fragment936_4
import com.awesomeapp.checkoutsetting.Repository936_5
import com.awesomeapp.articlenotification.Api924_6
import com.awesomeapp.mapnotification.Api920_6
import com.awesomeapp.sessionnotification.Api904_6
import com.awesomeapp.checkoutsetting.Api936_6

@Module
@InstallIn(SingletonComponent::class)
object Module_936 {
    @Provides
    @Singleton
    fun provideRepository936_5(
        api0: Api924_6 = Api924_6(),
        api1: Api920_6 = Api920_6(),
        api2: Api904_6 = Api904_6()
    ): Repository936_5 {
        return Repository936_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi936_6(): Api936_6 {
        return Api936_6()
    }
}