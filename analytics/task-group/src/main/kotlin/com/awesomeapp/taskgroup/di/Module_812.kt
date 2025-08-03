package com.awesomeapp.taskgroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.taskgroup.Viewmodel812_1
import com.awesomeapp.taskgroup.Activity812_2
import com.awesomeapp.taskgroup.Activity812_3
import com.awesomeapp.taskgroup.Fragment812_4
import com.awesomeapp.taskgroup.Repository812_5
import com.awesomeapp.playlistshare.Api784_6
import com.awesomeapp.identitygroup.Api788_6
import com.awesomeapp.newsshare.Api776_6
import com.awesomeapp.profilegroup.Api792_6
import com.awesomeapp.taskgroup.Api812_6

@Module
@InstallIn(SingletonComponent::class)
object Module_812 {
    @Provides
    @Singleton
    fun provideRepository812_5(
        api0: Api784_6 = Api784_6(),
        api1: Api788_6 = Api788_6(),
        api2: Api776_6 = Api776_6(),
        api3: Api792_6 = Api792_6()
    ): Repository812_5 {
        return Repository812_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi812_6(): Api812_6 {
        return Api812_6()
    }
}