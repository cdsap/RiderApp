package com.awesomeapp.logsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logsetting.Viewmodel956_1
import com.awesomeapp.logsetting.Activity956_2
import com.awesomeapp.logsetting.Activity956_3
import com.awesomeapp.logsetting.Fragment956_4
import com.awesomeapp.logsetting.Repository956_5
import com.awesomeapp.gallerynotification.Api928_6
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.logsetting.Api956_6

@Module
@InstallIn(SingletonComponent::class)
object Module_956 {
    @Provides
    @Singleton
    fun provideRepository956_5(
        api0: Api928_6 = Api928_6(),
        api1: Api948_6 = Api948_6()
    ): Repository956_5 {
        return Repository956_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi956_6(): Api956_6 {
        return Api956_6()
    }
}