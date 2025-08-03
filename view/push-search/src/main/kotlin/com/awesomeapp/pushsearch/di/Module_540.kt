package com.awesomeapp.pushsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.pushsearch.Viewmodel540_1
import com.awesomeapp.pushsearch.Activity540_2
import com.awesomeapp.pushsearch.Activity540_3
import com.awesomeapp.pushsearch.Fragment540_4
import com.awesomeapp.pushsearch.Repository540_5
import com.awesomeapp.sessionpost.Api512_6
import com.awesomeapp.eventpost.Api520_6
import com.awesomeapp.pushsearch.Api540_6

@Module
@InstallIn(SingletonComponent::class)
object Module_540 {
    @Provides
    @Singleton
    fun provideRepository540_5(
        api0: Api512_6 = Api512_6(),
        api1: Api520_6 = Api520_6()
    ): Repository540_5 {
        return Repository540_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi540_6(): Api540_6 {
        return Api540_6()
    }
}