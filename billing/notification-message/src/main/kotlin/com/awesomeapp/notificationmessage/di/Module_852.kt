package com.awesomeapp.notificationmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.notificationmessage.Viewmodel852_1
import com.awesomeapp.notificationmessage.Activity852_2
import com.awesomeapp.notificationmessage.Activity852_3
import com.awesomeapp.notificationmessage.Fragment852_4
import com.awesomeapp.notificationmessage.Repository852_5
import com.awesomeapp.videogroup.Api828_6
import com.awesomeapp.notificationmessage.Api852_6

@Module
@InstallIn(SingletonComponent::class)
object Module_852 {
    @Provides
    @Singleton
    fun provideRepository852_5(
        api0: Api828_6 = Api828_6()
    ): Repository852_5 {
        return Repository852_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi852_6(): Api852_6 {
        return Api852_6()
    }
}