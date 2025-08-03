package com.awesomeapp.articlesync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.articlesync.Viewmodel728_1
import com.awesomeapp.articlesync.Activity728_2
import com.awesomeapp.articlesync.Activity728_3
import com.awesomeapp.articlesync.Fragment728_4
import com.awesomeapp.articlesync.Repository728_5
import com.awesomeapp.articlesync.Api728_6

@Module
@InstallIn(SingletonComponent::class)
object Module_728 {
    @Provides
    @Singleton
    fun provideRepository728_5(): Repository728_5 {
        return Repository728_5()
    }

    @Provides
    @Singleton
    fun provideApi728_6(): Api728_6 {
        return Api728_6()
    }
}