package com.awesomeapp.filesearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.filesearch.Viewmodel572_1
import com.awesomeapp.filesearch.Activity572_2
import com.awesomeapp.filesearch.Activity572_3
import com.awesomeapp.filesearch.Fragment572_4
import com.awesomeapp.filesearch.Repository572_5
import com.awesomeapp.filesearch.Api572_6

@Module
@InstallIn(SingletonComponent::class)
object Module_572 {
    @Provides
    @Singleton
    fun provideRepository572_5(): Repository572_5 {
        return Repository572_5()
    }

    @Provides
    @Singleton
    fun provideApi572_6(): Api572_6 {
        return Api572_6()
    }
}