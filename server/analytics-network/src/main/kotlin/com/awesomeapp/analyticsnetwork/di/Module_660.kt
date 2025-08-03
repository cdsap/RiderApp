package com.awesomeapp.analyticsnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.analyticsnetwork.Viewmodel660_1
import com.awesomeapp.analyticsnetwork.Activity660_2
import com.awesomeapp.analyticsnetwork.Activity660_3
import com.awesomeapp.analyticsnetwork.Fragment660_4
import com.awesomeapp.analyticsnetwork.Repository660_5
import com.awesomeapp.analyticsnetwork.Api660_6

@Module
@InstallIn(SingletonComponent::class)
object Module_660 {
    @Provides
    @Singleton
    fun provideRepository660_5(): Repository660_5 {
        return Repository660_5()
    }

    @Provides
    @Singleton
    fun provideApi660_6(): Api660_6 {
        return Api660_6()
    }
}