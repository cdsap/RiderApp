package com.awesomeapp.playlistsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.playlistsearch.Viewmodel588_1
import com.awesomeapp.playlistsearch.Activity588_2
import com.awesomeapp.playlistsearch.Activity588_3
import com.awesomeapp.playlistsearch.Fragment588_4
import com.awesomeapp.playlistsearch.Repository588_5
import com.awesomeapp.groupsearch.Api556_6
import com.awesomeapp.locationsearch.Api552_6
import com.awesomeapp.logsearch.Api564_6
import com.awesomeapp.filesearch.Api572_6
import com.awesomeapp.playlistsearch.Api588_6

@Module
@InstallIn(SingletonComponent::class)
object Module_588 {
    @Provides
    @Singleton
    fun provideRepository588_5(
        api0: Api556_6 = Api556_6(),
        api1: Api552_6 = Api552_6(),
        api2: Api564_6 = Api564_6(),
        api3: Api572_6 = Api572_6()
    ): Repository588_5 {
        return Repository588_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi588_6(): Api588_6 {
        return Api588_6()
    }
}