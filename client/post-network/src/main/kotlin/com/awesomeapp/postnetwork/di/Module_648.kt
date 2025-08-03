package com.awesomeapp.postnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.postnetwork.Viewmodel648_1
import com.awesomeapp.postnetwork.Activity648_2
import com.awesomeapp.postnetwork.Activity648_3
import com.awesomeapp.postnetwork.Fragment648_4
import com.awesomeapp.postnetwork.Repository648_5
import com.awesomeapp.timerlocation.Api620_6
import com.awesomeapp.postnetwork.Api648_6

@Module
@InstallIn(SingletonComponent::class)
object Module_648 {
    @Provides
    @Singleton
    fun provideRepository648_5(
        api0: Api620_6 = Api620_6()
    ): Repository648_5 {
        return Repository648_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi648_6(): Api648_6 {
        return Api648_6()
    }
}