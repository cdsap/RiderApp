package com.awesomeapp.playlistprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.playlistprofile.Viewmodel392_1
import com.awesomeapp.playlistprofile.Activity392_2
import com.awesomeapp.playlistprofile.Activity392_3
import com.awesomeapp.playlistprofile.Fragment392_4
import com.awesomeapp.playlistprofile.Repository392_5
import com.awesomeapp.feedprofile.Api352_6
import com.awesomeapp.logprofile.Api368_6
import com.awesomeapp.groupprofile.Api360_6
import com.awesomeapp.calendarprofile.Api372_6
import com.awesomeapp.accountprofile.Api364_6
import com.awesomeapp.locationprofile.Api356_6
import com.awesomeapp.playlistprofile.Api392_6

@Module
@InstallIn(SingletonComponent::class)
object Module_392 {
    @Provides
    @Singleton
    fun provideRepository392_5(
        api0: Api352_6 = Api352_6(),
        api1: Api368_6 = Api368_6(),
        api2: Api360_6 = Api360_6(),
        api3: Api372_6 = Api372_6(),
        api4: Api364_6 = Api364_6(),
        api5: Api356_6 = Api356_6()
    ): Repository392_5 {
        return Repository392_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi392_6(): Api392_6 {
        return Api392_6()
    }
}