package com.awesomeapp.logsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logsearch.Viewmodel564_1
import com.awesomeapp.logsearch.Activity564_2
import com.awesomeapp.logsearch.Activity564_3
import com.awesomeapp.logsearch.Fragment564_4
import com.awesomeapp.logsearch.Repository564_5
import com.awesomeapp.feedsearch.Api548_6
import com.awesomeapp.pushsearch.Api540_6
import com.awesomeapp.logsearch.Api564_6

@Module
@InstallIn(SingletonComponent::class)
object Module_564 {
    @Provides
    @Singleton
    fun provideRepository564_5(
        api0: Api548_6 = Api548_6(),
        api1: Api540_6 = Api540_6()
    ): Repository564_5 {
        return Repository564_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi564_6(): Api564_6 {
        return Api564_6()
    }
}