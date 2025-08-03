package com.awesomeapp.syncmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.syncmessage.Viewmodel848_1
import com.awesomeapp.syncmessage.Activity848_2
import com.awesomeapp.syncmessage.Activity848_3
import com.awesomeapp.syncmessage.Fragment848_4
import com.awesomeapp.syncmessage.Repository848_5
import com.awesomeapp.syncmessage.Api848_6

@Module
@InstallIn(SingletonComponent::class)
object Module_848 {
    @Provides
    @Singleton
    fun provideRepository848_5(): Repository848_5 {
        return Repository848_5()
    }

    @Provides
    @Singleton
    fun provideApi848_6(): Api848_6 {
        return Api848_6()
    }
}