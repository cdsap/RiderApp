package com.awesomeapp.settinglocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.settinglocation.Viewmodel608_1
import com.awesomeapp.settinglocation.Activity608_2
import com.awesomeapp.settinglocation.Activity608_3
import com.awesomeapp.settinglocation.Fragment608_4
import com.awesomeapp.settinglocation.Repository608_5
import com.awesomeapp.listsearch.Api576_6
import com.awesomeapp.profilelocation.Api596_6
import com.awesomeapp.searchlocation.Api600_6
import com.awesomeapp.playlistsearch.Api588_6
import com.awesomeapp.identitylocation.Api592_6
import com.awesomeapp.settinglocation.Api608_6

@Module
@InstallIn(SingletonComponent::class)
object Module_608 {
    @Provides
    @Singleton
    fun provideRepository608_5(
        api0: Api576_6 = Api576_6(),
        api1: Api596_6 = Api596_6(),
        api2: Api600_6 = Api600_6(),
        api3: Api588_6 = Api588_6(),
        api4: Api592_6 = Api592_6()
    ): Repository608_5 {
        return Repository608_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi608_6(): Api608_6 {
        return Api608_6()
    }
}