package com.awesomeapp.weathermessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.weathermessage.Viewmodel872_1
import com.awesomeapp.weathermessage.Activity872_2
import com.awesomeapp.weathermessage.Activity872_3
import com.awesomeapp.weathermessage.Fragment872_4
import com.awesomeapp.weathermessage.Repository872_5
import com.awesomeapp.weathermessage.Api872_6

@Module
@InstallIn(SingletonComponent::class)
object Module_872 {
    @Provides
    @Singleton
    fun provideRepository872_5(): Repository872_5 {
        return Repository872_5()
    }

    @Provides
    @Singleton
    fun provideApi872_6(): Api872_6 {
        return Api872_6()
    }
}