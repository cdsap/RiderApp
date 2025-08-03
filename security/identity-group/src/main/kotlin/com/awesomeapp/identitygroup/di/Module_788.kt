package com.awesomeapp.identitygroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.identitygroup.Viewmodel788_1
import com.awesomeapp.identitygroup.Activity788_2
import com.awesomeapp.identitygroup.Activity788_3
import com.awesomeapp.identitygroup.Fragment788_4
import com.awesomeapp.identitygroup.Repository788_5
import com.awesomeapp.calendarshare.Api764_6
import com.awesomeapp.fileshare.Api768_6
import com.awesomeapp.accountshare.Api756_6
import com.awesomeapp.groupshare.Api752_6
import com.awesomeapp.identitygroup.Api788_6

@Module
@InstallIn(SingletonComponent::class)
object Module_788 {
    @Provides
    @Singleton
    fun provideRepository788_5(
        api0: Api764_6 = Api764_6(),
        api1: Api768_6 = Api768_6(),
        api2: Api756_6 = Api756_6(),
        api3: Api752_6 = Api752_6()
    ): Repository788_5 {
        return Repository788_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi788_6(): Api788_6 {
        return Api788_6()
    }
}