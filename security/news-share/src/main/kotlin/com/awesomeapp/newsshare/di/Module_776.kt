package com.awesomeapp.newsshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.newsshare.Viewmodel776_1
import com.awesomeapp.newsshare.Activity776_2
import com.awesomeapp.newsshare.Activity776_3
import com.awesomeapp.newsshare.Fragment776_4
import com.awesomeapp.newsshare.Repository776_5
import com.awesomeapp.newsshare.Api776_6

@Module
@InstallIn(SingletonComponent::class)
object Module_776 {
    @Provides
    @Singleton
    fun provideRepository776_5(): Repository776_5 {
        return Repository776_5()
    }

    @Provides
    @Singleton
    fun provideApi776_6(): Api776_6 {
        return Api776_6()
    }
}