package com.awesomeapp.metricnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.metricnetwork.Viewmodel664_1
import com.awesomeapp.metricnetwork.Activity664_2
import com.awesomeapp.metricnetwork.Activity664_3
import com.awesomeapp.metricnetwork.Fragment664_4
import com.awesomeapp.metricnetwork.Repository664_5
import com.awesomeapp.usernetwork.Api644_6
import com.awesomeapp.audiolocation.Api636_6
import com.awesomeapp.metricnetwork.Api664_6

@Module
@InstallIn(SingletonComponent::class)
object Module_664 {
    @Provides
    @Singleton
    fun provideRepository664_5(
        api0: Api644_6 = Api644_6(),
        api1: Api636_6 = Api636_6()
    ): Repository664_5 {
        return Repository664_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi664_6(): Api664_6 {
        return Api664_6()
    }
}