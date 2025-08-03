package com.awesomeapp.usernetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.usernetwork.Viewmodel644_1
import com.awesomeapp.usernetwork.Activity644_2
import com.awesomeapp.usernetwork.Activity644_3
import com.awesomeapp.usernetwork.Fragment644_4
import com.awesomeapp.usernetwork.Repository644_5
import com.awesomeapp.usernetwork.Api644_6

@Module
@InstallIn(SingletonComponent::class)
object Module_644 {
    @Provides
    @Singleton
    fun provideRepository644_5(): Repository644_5 {
        return Repository644_5()
    }

    @Provides
    @Singleton
    fun provideApi644_6(): Api644_6 {
        return Api644_6()
    }
}