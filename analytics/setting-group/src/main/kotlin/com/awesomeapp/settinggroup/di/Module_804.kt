package com.awesomeapp.settinggroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.settinggroup.Viewmodel804_1
import com.awesomeapp.settinggroup.Activity804_2
import com.awesomeapp.settinggroup.Activity804_3
import com.awesomeapp.settinggroup.Fragment804_4
import com.awesomeapp.settinggroup.Repository804_5
import com.awesomeapp.searchgroup.Api796_6
import com.awesomeapp.newsshare.Api776_6
import com.awesomeapp.profilegroup.Api792_6
import com.awesomeapp.settinggroup.Api804_6

@Module
@InstallIn(SingletonComponent::class)
object Module_804 {
    @Provides
    @Singleton
    fun provideRepository804_5(
        api0: Api796_6 = Api796_6(),
        api1: Api776_6 = Api776_6(),
        api2: Api792_6 = Api792_6()
    ): Repository804_5 {
        return Repository804_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi804_6(): Api804_6 {
        return Api804_6()
    }
}