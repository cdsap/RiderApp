package com.awesomeapp.profilelocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.profilelocation.Viewmodel596_1
import com.awesomeapp.profilelocation.Activity596_2
import com.awesomeapp.profilelocation.Activity596_3
import com.awesomeapp.profilelocation.Fragment596_4
import com.awesomeapp.profilelocation.Repository596_5
import com.awesomeapp.accountsearch.Api560_6
import com.awesomeapp.logsearch.Api564_6
import com.awesomeapp.calendarsearch.Api568_6
import com.awesomeapp.profilelocation.Api596_6

@Module
@InstallIn(SingletonComponent::class)
object Module_596 {
    @Provides
    @Singleton
    fun provideRepository596_5(
        api0: Api560_6 = Api560_6(),
        api1: Api564_6 = Api564_6(),
        api2: Api568_6 = Api568_6()
    ): Repository596_5 {
        return Repository596_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi596_6(): Api596_6 {
        return Api596_6()
    }
}