package com.awesomeapp.checkoutsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.checkoutsearch.Viewmodel544_1
import com.awesomeapp.checkoutsearch.Activity544_2
import com.awesomeapp.checkoutsearch.Activity544_3
import com.awesomeapp.checkoutsearch.Fragment544_4
import com.awesomeapp.checkoutsearch.Repository544_5
import com.awesomeapp.documentpost.Api524_6
import com.awesomeapp.eventpost.Api520_6
import com.awesomeapp.sessionpost.Api512_6
import com.awesomeapp.checkoutsearch.Api544_6

@Module
@InstallIn(SingletonComponent::class)
object Module_544 {
    @Provides
    @Singleton
    fun provideRepository544_5(
        api0: Api524_6 = Api524_6(),
        api1: Api520_6 = Api520_6(),
        api2: Api512_6 = Api512_6()
    ): Repository544_5 {
        return Repository544_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi544_6(): Api544_6 {
        return Api544_6()
    }
}