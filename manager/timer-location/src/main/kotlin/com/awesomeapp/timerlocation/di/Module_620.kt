package com.awesomeapp.timerlocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.timerlocation.Viewmodel620_1
import com.awesomeapp.timerlocation.Activity620_2
import com.awesomeapp.timerlocation.Activity620_3
import com.awesomeapp.timerlocation.Fragment620_4
import com.awesomeapp.timerlocation.Repository620_5
import com.awesomeapp.profilelocation.Api596_6
import com.awesomeapp.searchlocation.Api600_6
import com.awesomeapp.playlistsearch.Api588_6
import com.awesomeapp.listsearch.Api576_6
import com.awesomeapp.timerlocation.Api620_6

@Module
@InstallIn(SingletonComponent::class)
object Module_620 {
    @Provides
    @Singleton
    fun provideRepository620_5(
        api0: Api596_6 = Api596_6(),
        api1: Api600_6 = Api600_6(),
        api2: Api588_6 = Api588_6(),
        api3: Api576_6 = Api576_6()
    ): Repository620_5 {
        return Repository620_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi620_6(): Api620_6 {
        return Api620_6()
    }
}