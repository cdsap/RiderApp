package com.awesomeapp.timergroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.timergroup.Viewmodel816_1
import com.awesomeapp.timergroup.Activity816_2
import com.awesomeapp.timergroup.Activity816_3
import com.awesomeapp.timergroup.Fragment816_4
import com.awesomeapp.timergroup.Repository816_5
import com.awesomeapp.playlistshare.Api784_6
import com.awesomeapp.profilegroup.Api792_6
import com.awesomeapp.sharegroup.Api800_6
import com.awesomeapp.searchgroup.Api796_6
import com.awesomeapp.newsshare.Api776_6
import com.awesomeapp.timergroup.Api816_6

@Module
@InstallIn(SingletonComponent::class)
object Module_816 {
    @Provides
    @Singleton
    fun provideRepository816_5(
        api0: Api784_6 = Api784_6(),
        api1: Api792_6 = Api792_6(),
        api2: Api800_6 = Api800_6(),
        api3: Api796_6 = Api796_6(),
        api4: Api776_6 = Api776_6()
    ): Repository816_5 {
        return Repository816_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi816_6(): Api816_6 {
        return Api816_6()
    }
}