package com.awesomeapp.commentsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.commentsync.Viewmodel696_1
import com.awesomeapp.commentsync.Activity696_2
import com.awesomeapp.commentsync.Activity696_3
import com.awesomeapp.commentsync.Fragment696_4
import com.awesomeapp.commentsync.Repository696_5
import com.awesomeapp.commentsync.Api696_6

@Module
@InstallIn(SingletonComponent::class)
object Module_696 {
    @Provides
    @Singleton
    fun provideRepository696_5(): Repository696_5 {
        return Repository696_5()
    }

    @Provides
    @Singleton
    fun provideApi696_6(): Api696_6 {
        return Api696_6()
    }
}