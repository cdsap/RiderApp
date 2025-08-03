package com.awesomeapp.notemessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.notemessage.Viewmodel868_1
import com.awesomeapp.notemessage.Activity868_2
import com.awesomeapp.notemessage.Activity868_3
import com.awesomeapp.notemessage.Fragment868_4
import com.awesomeapp.notemessage.Repository868_5
import com.awesomeapp.syncmessage.Api848_6
import com.awesomeapp.audiogroup.Api832_6
import com.awesomeapp.videogroup.Api828_6
import com.awesomeapp.notemessage.Api868_6

@Module
@InstallIn(SingletonComponent::class)
object Module_868 {
    @Provides
    @Singleton
    fun provideRepository868_5(
        api0: Api848_6 = Api848_6(),
        api1: Api832_6 = Api832_6(),
        api2: Api828_6 = Api828_6()
    ): Repository868_5 {
        return Repository868_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi868_6(): Api868_6 {
        return Api868_6()
    }
}