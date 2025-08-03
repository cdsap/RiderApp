package com.awesomeapp.alarmmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.alarmmessage.Viewmodel864_1
import com.awesomeapp.alarmmessage.Activity864_2
import com.awesomeapp.alarmmessage.Activity864_3
import com.awesomeapp.alarmmessage.Fragment864_4
import com.awesomeapp.alarmmessage.Repository864_5
import com.awesomeapp.loginmessage.Api836_6
import com.awesomeapp.postmessage.Api844_6
import com.awesomeapp.audiogroup.Api832_6
import com.awesomeapp.videogroup.Api828_6
import com.awesomeapp.usermessage.Api840_6
import com.awesomeapp.alarmmessage.Api864_6

@Module
@InstallIn(SingletonComponent::class)
object Module_864 {
    @Provides
    @Singleton
    fun provideRepository864_5(
        api0: Api836_6 = Api836_6(),
        api1: Api844_6 = Api844_6(),
        api2: Api832_6 = Api832_6(),
        api3: Api828_6 = Api828_6(),
        api4: Api840_6 = Api840_6()
    ): Repository864_5 {
        return Repository864_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi864_6(): Api864_6 {
        return Api864_6()
    }
}