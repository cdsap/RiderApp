package com.awesomeapp.notenetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.notenetwork.Viewmodel672_1
import com.awesomeapp.notenetwork.Activity672_2
import com.awesomeapp.notenetwork.Activity672_3
import com.awesomeapp.notenetwork.Fragment672_4
import com.awesomeapp.notenetwork.Repository672_5
import com.awesomeapp.forecastlocation.Api628_6
import com.awesomeapp.postnetwork.Api648_6
import com.awesomeapp.usernetwork.Api644_6
import com.awesomeapp.notenetwork.Api672_6

@Module
@InstallIn(SingletonComponent::class)
object Module_672 {
    @Provides
    @Singleton
    fun provideRepository672_5(
        api0: Api628_6 = Api628_6(),
        api1: Api648_6 = Api648_6(),
        api2: Api644_6 = Api644_6()
    ): Repository672_5 {
        return Repository672_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi672_6(): Api672_6 {
        return Api672_6()
    }
}