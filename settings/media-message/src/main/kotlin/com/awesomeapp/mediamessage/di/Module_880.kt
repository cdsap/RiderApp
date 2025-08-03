package com.awesomeapp.mediamessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.mediamessage.Viewmodel880_1
import com.awesomeapp.mediamessage.Activity880_2
import com.awesomeapp.mediamessage.Activity880_3
import com.awesomeapp.mediamessage.Fragment880_4
import com.awesomeapp.mediamessage.Repository880_5
import com.awesomeapp.notificationmessage.Api852_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.mediamessage.Api880_6

@Module
@InstallIn(SingletonComponent::class)
object Module_880 {
    @Provides
    @Singleton
    fun provideRepository880_5(
        api0: Api852_6 = Api852_6(),
        api1: Api868_6 = Api868_6()
    ): Repository880_5 {
        return Repository880_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi880_6(): Api880_6 {
        return Api880_6()
    }
}