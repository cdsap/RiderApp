package com.awesomeapp.pushprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.pushprofile.Viewmodel344_1
import com.awesomeapp.pushprofile.Activity344_2
import com.awesomeapp.pushprofile.Activity344_3
import com.awesomeapp.pushprofile.Fragment344_4
import com.awesomeapp.pushprofile.Repository344_5
import com.awesomeapp.pushprofile.Api344_6

@Module
@InstallIn(SingletonComponent::class)
object Module_344 {
    @Provides
    @Singleton
    fun provideRepository344_5(): Repository344_5 {
        return Repository344_5()
    }

    @Provides
    @Singleton
    fun provideApi344_6(): Api344_6 {
        return Api344_6()
    }
}