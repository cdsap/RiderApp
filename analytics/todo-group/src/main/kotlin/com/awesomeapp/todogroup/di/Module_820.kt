package com.awesomeapp.todogroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.todogroup.Viewmodel820_1
import com.awesomeapp.todogroup.Activity820_2
import com.awesomeapp.todogroup.Activity820_3
import com.awesomeapp.todogroup.Fragment820_4
import com.awesomeapp.todogroup.Repository820_5
import com.awesomeapp.photoshare.Api780_6
import com.awesomeapp.newsshare.Api776_6
import com.awesomeapp.searchgroup.Api796_6
import com.awesomeapp.sharegroup.Api800_6
import com.awesomeapp.playlistshare.Api784_6
import com.awesomeapp.todogroup.Api820_6

@Module
@InstallIn(SingletonComponent::class)
object Module_820 {
    @Provides
    @Singleton
    fun provideRepository820_5(
        api0: Api780_6 = Api780_6(),
        api1: Api776_6 = Api776_6(),
        api2: Api796_6 = Api796_6(),
        api3: Api800_6 = Api800_6(),
        api4: Api784_6 = Api784_6()
    ): Repository820_5 {
        return Repository820_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi820_6(): Api820_6 {
        return Api820_6()
    }
}