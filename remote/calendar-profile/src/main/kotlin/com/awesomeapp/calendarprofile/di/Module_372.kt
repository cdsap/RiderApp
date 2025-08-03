package com.awesomeapp.calendarprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.calendarprofile.Viewmodel372_1
import com.awesomeapp.calendarprofile.Activity372_2
import com.awesomeapp.calendarprofile.Activity372_3
import com.awesomeapp.calendarprofile.Fragment372_4
import com.awesomeapp.calendarprofile.Repository372_5
import com.awesomeapp.mapuser.Api332_6
import com.awesomeapp.pushprofile.Api344_6
import com.awesomeapp.calendarprofile.Api372_6

@Module
@InstallIn(SingletonComponent::class)
object Module_372 {
    @Provides
    @Singleton
    fun provideRepository372_5(
        api0: Api332_6 = Api332_6(),
        api1: Api344_6 = Api344_6()
    ): Repository372_5 {
        return Repository372_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi372_6(): Api372_6 {
        return Api372_6()
    }
}