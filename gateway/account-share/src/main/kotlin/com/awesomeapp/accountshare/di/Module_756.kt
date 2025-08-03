package com.awesomeapp.accountshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.accountshare.Viewmodel756_1
import com.awesomeapp.accountshare.Activity756_2
import com.awesomeapp.accountshare.Activity756_3
import com.awesomeapp.accountshare.Fragment756_4
import com.awesomeapp.accountshare.Repository756_5
import com.awesomeapp.accountshare.Api756_6

@Module
@InstallIn(SingletonComponent::class)
object Module_756 {
    @Provides
    @Singleton
    fun provideRepository756_5(): Repository756_5 {
        return Repository756_5()
    }

    @Provides
    @Singleton
    fun provideApi756_6(): Api756_6 {
        return Api756_6()
    }
}