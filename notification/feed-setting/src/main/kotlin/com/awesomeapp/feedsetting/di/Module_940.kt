package com.awesomeapp.feedsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedsetting.Viewmodel940_1
import com.awesomeapp.feedsetting.Activity940_2
import com.awesomeapp.feedsetting.Activity940_3
import com.awesomeapp.feedsetting.Fragment940_4
import com.awesomeapp.feedsetting.Repository940_5
import com.awesomeapp.feedsetting.Api940_6

@Module
@InstallIn(SingletonComponent::class)
object Module_940 {
    @Provides
    @Singleton
    fun provideRepository940_5(): Repository940_5 {
        return Repository940_5()
    }

    @Provides
    @Singleton
    fun provideApi940_6(): Api940_6 {
        return Api940_6()
    }
}