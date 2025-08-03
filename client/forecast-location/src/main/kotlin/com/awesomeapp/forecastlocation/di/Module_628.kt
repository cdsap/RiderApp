package com.awesomeapp.forecastlocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.forecastlocation.Viewmodel628_1
import com.awesomeapp.forecastlocation.Activity628_2
import com.awesomeapp.forecastlocation.Activity628_3
import com.awesomeapp.forecastlocation.Fragment628_4
import com.awesomeapp.forecastlocation.Repository628_5
import com.awesomeapp.forecastlocation.Api628_6

@Module
@InstallIn(SingletonComponent::class)
object Module_628 {
    @Provides
    @Singleton
    fun provideRepository628_5(): Repository628_5 {
        return Repository628_5()
    }

    @Provides
    @Singleton
    fun provideApi628_6(): Api628_6 {
        return Api628_6()
    }
}