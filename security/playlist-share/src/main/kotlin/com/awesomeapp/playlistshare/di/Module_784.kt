package com.awesomeapp.playlistshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.playlistshare.Viewmodel784_1
import com.awesomeapp.playlistshare.Activity784_2
import com.awesomeapp.playlistshare.Activity784_3
import com.awesomeapp.playlistshare.Fragment784_4
import com.awesomeapp.playlistshare.Repository784_5
import com.awesomeapp.listshare.Api772_6
import com.awesomeapp.logshare.Api760_6
import com.awesomeapp.playlistshare.Api784_6

@Module
@InstallIn(SingletonComponent::class)
object Module_784 {
    @Provides
    @Singleton
    fun provideRepository784_5(
        api0: Api772_6 = Api772_6(),
        api1: Api760_6 = Api760_6()
    ): Repository784_5 {
        return Repository784_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi784_6(): Api784_6 {
        return Api784_6()
    }
}