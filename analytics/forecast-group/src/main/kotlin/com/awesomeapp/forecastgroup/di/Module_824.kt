package com.awesomeapp.forecastgroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.forecastgroup.Viewmodel824_1
import com.awesomeapp.forecastgroup.Activity824_2
import com.awesomeapp.forecastgroup.Activity824_3
import com.awesomeapp.forecastgroup.Fragment824_4
import com.awesomeapp.forecastgroup.Repository824_5
import com.awesomeapp.forecastgroup.Api824_6

@Module
@InstallIn(SingletonComponent::class)
object Module_824 {
    @Provides
    @Singleton
    fun provideRepository824_5(): Repository824_5 {
        return Repository824_5()
    }

    @Provides
    @Singleton
    fun provideApi824_6(): Api824_6 {
        return Api824_6()
    }
}