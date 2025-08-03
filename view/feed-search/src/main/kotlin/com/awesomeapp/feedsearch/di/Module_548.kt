package com.awesomeapp.feedsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedsearch.Viewmodel548_1
import com.awesomeapp.feedsearch.Activity548_2
import com.awesomeapp.feedsearch.Activity548_3
import com.awesomeapp.feedsearch.Fragment548_4
import com.awesomeapp.feedsearch.Repository548_5
import com.awesomeapp.feedsearch.Api548_6

@Module
@InstallIn(SingletonComponent::class)
object Module_548 {
    @Provides
    @Singleton
    fun provideRepository548_5(): Repository548_5 {
        return Repository548_5()
    }

    @Provides
    @Singleton
    fun provideApi548_6(): Api548_6 {
        return Api548_6()
    }
}