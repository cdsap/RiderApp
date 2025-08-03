package com.awesomeapp.shareaccount.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.shareaccount.Viewmodel996_1
import com.awesomeapp.shareaccount.Activity996_2
import com.awesomeapp.shareaccount.Activity996_3
import com.awesomeapp.shareaccount.Fragment996_4
import com.awesomeapp.shareaccount.Repository996_5
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.accountsetting.Api952_6
import com.awesomeapp.calendarsetting.Api960_6
import com.awesomeapp.shareaccount.Api996_6

@Module
@InstallIn(SingletonComponent::class)
object Module_996 {
    @Provides
    @Singleton
    fun provideRepository996_5(
        api0: Api956_6 = Api956_6(),
        api1: Api952_6 = Api952_6(),
        api2: Api960_6 = Api960_6()
    ): Repository996_5 {
        return Repository996_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi996_6(): Api996_6 {
        return Api996_6()
    }
}