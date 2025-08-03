package com.awesomeapp.podcastcomment.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.podcastcomment.Viewmodel484_1
import com.awesomeapp.podcastcomment.Activity484_2
import com.awesomeapp.podcastcomment.Activity484_3
import com.awesomeapp.podcastcomment.Fragment484_4
import com.awesomeapp.podcastcomment.Repository484_5
import com.awesomeapp.metriccomment.Api468_6
import com.awesomeapp.notificationcomment.Api460_6
import com.awesomeapp.podcastcomment.Api484_6

@Module
@InstallIn(SingletonComponent::class)
object Module_484 {
    @Provides
    @Singleton
    fun provideRepository484_5(
        api0: Api468_6 = Api468_6(),
        api1: Api460_6 = Api460_6()
    ): Repository484_5 {
        return Repository484_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi484_6(): Api484_6 {
        return Api484_6()
    }
}