package com.awesomeapp.profileaccount.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.profileaccount.Viewmodel988_1
import com.awesomeapp.profileaccount.Activity988_2
import com.awesomeapp.profileaccount.Activity988_3
import com.awesomeapp.profileaccount.Fragment988_4
import com.awesomeapp.profileaccount.Repository988_5
import com.awesomeapp.filesetting.Api964_6
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.listsetting.Api968_6
import com.awesomeapp.profileaccount.Api988_6

@Module
@InstallIn(SingletonComponent::class)
object Module_988 {
    @Provides
    @Singleton
    fun provideRepository988_5(
        api0: Api964_6 = Api964_6(),
        api1: Api956_6 = Api956_6(),
        api2: Api968_6 = Api968_6()
    ): Repository988_5 {
        return Repository988_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi988_6(): Api988_6 {
        return Api988_6()
    }
}