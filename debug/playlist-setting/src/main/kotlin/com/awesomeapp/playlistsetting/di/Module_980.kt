package com.awesomeapp.playlistsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.playlistsetting.Viewmodel980_1
import com.awesomeapp.playlistsetting.Activity980_2
import com.awesomeapp.playlistsetting.Activity980_3
import com.awesomeapp.playlistsetting.Fragment980_4
import com.awesomeapp.playlistsetting.Repository980_5
import com.awesomeapp.newssetting.Api972_6
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.listsetting.Api968_6
import com.awesomeapp.filesetting.Api964_6
import com.awesomeapp.playlistsetting.Api980_6

@Module
@InstallIn(SingletonComponent::class)
object Module_980 {
    @Provides
    @Singleton
    fun provideRepository980_5(
        api0: Api972_6 = Api972_6(),
        api1: Api956_6 = Api956_6(),
        api2: Api968_6 = Api968_6(),
        api3: Api964_6 = Api964_6()
    ): Repository980_5 {
        return Repository980_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi980_6(): Api980_6 {
        return Api980_6()
    }
}