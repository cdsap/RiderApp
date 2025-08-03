package com.awesomeapp.settingfeed.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.settingfeed.Viewmodel412_1
import com.awesomeapp.settingfeed.Activity412_2
import com.awesomeapp.settingfeed.Activity412_3
import com.awesomeapp.settingfeed.Fragment412_4
import com.awesomeapp.settingfeed.Repository412_5
import com.awesomeapp.settingfeed.Api412_6

@Module
@InstallIn(SingletonComponent::class)
object Module_412 {
    @Provides
    @Singleton
    fun provideRepository412_5(): Repository412_5 {
        return Repository412_5()
    }

    @Provides
    @Singleton
    fun provideApi412_6(): Api412_6 {
        return Api412_6()
    }
}