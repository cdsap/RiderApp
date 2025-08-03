package com.awesomeapp.identityfeed.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.identityfeed.Viewmodel396_1
import com.awesomeapp.identityfeed.Activity396_2
import com.awesomeapp.identityfeed.Activity396_3
import com.awesomeapp.identityfeed.Fragment396_4
import com.awesomeapp.identityfeed.Repository396_5
import com.awesomeapp.identityfeed.Api396_6

@Module
@InstallIn(SingletonComponent::class)
object Module_396 {
    @Provides
    @Singleton
    fun provideRepository396_5(): Repository396_5 {
        return Repository396_5()
    }

    @Provides
    @Singleton
    fun provideApi396_6(): Api396_6 {
        return Api396_6()
    }
}