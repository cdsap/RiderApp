package com.awesomeapp.syncnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.syncnetwork.Viewmodel652_1
import com.awesomeapp.syncnetwork.Activity652_2
import com.awesomeapp.syncnetwork.Activity652_3
import com.awesomeapp.syncnetwork.Fragment652_4
import com.awesomeapp.syncnetwork.Repository652_5
import com.awesomeapp.usernetwork.Api644_6
import com.awesomeapp.videolocation.Api632_6
import com.awesomeapp.audiolocation.Api636_6
import com.awesomeapp.syncnetwork.Api652_6

@Module
@InstallIn(SingletonComponent::class)
object Module_652 {
    @Provides
    @Singleton
    fun provideRepository652_5(
        api0: Api644_6 = Api644_6(),
        api1: Api632_6 = Api632_6(),
        api2: Api636_6 = Api636_6()
    ): Repository652_5 {
        return Repository652_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi652_6(): Api652_6 {
        return Api652_6()
    }
}