package com.awesomeapp.filesetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.filesetting.Viewmodel964_1
import com.awesomeapp.filesetting.Activity964_2
import com.awesomeapp.filesetting.Activity964_3
import com.awesomeapp.filesetting.Fragment964_4
import com.awesomeapp.filesetting.Repository964_5
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.pushsetting.Api932_6
import com.awesomeapp.locationsetting.Api944_6
import com.awesomeapp.feedsetting.Api940_6
import com.awesomeapp.filesetting.Api964_6

@Module
@InstallIn(SingletonComponent::class)
object Module_964 {
    @Provides
    @Singleton
    fun provideRepository964_5(
        api0: Api948_6 = Api948_6(),
        api1: Api932_6 = Api932_6(),
        api2: Api944_6 = Api944_6(),
        api3: Api940_6 = Api940_6()
    ): Repository964_5 {
        return Repository964_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi964_6(): Api964_6 {
        return Api964_6()
    }
}