package com.awesomeapp.fileshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.fileshare.Viewmodel768_1
import com.awesomeapp.fileshare.Activity768_2
import com.awesomeapp.fileshare.Activity768_3
import com.awesomeapp.fileshare.Fragment768_4
import com.awesomeapp.fileshare.Repository768_5
import com.awesomeapp.fileshare.Api768_6

@Module
@InstallIn(SingletonComponent::class)
object Module_768 {
    @Provides
    @Singleton
    fun provideRepository768_5(): Repository768_5 {
        return Repository768_5()
    }

    @Provides
    @Singleton
    fun provideApi768_6(): Api768_6 {
        return Api768_6()
    }
}