package com.awesomeapp.networkpost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.networkpost.Viewmodel504_1
import com.awesomeapp.networkpost.Activity504_2
import com.awesomeapp.networkpost.Activity504_3
import com.awesomeapp.networkpost.Fragment504_4
import com.awesomeapp.networkpost.Repository504_5
import com.awesomeapp.networkpost.Api504_6

@Module
@InstallIn(SingletonComponent::class)
object Module_504 {
    @Provides
    @Singleton
    fun provideRepository504_5(): Repository504_5 {
        return Repository504_5()
    }

    @Provides
    @Singleton
    fun provideApi504_6(): Api504_6 {
        return Api504_6()
    }
}