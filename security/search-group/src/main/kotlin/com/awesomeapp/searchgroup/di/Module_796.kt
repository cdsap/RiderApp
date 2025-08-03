package com.awesomeapp.searchgroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.searchgroup.Viewmodel796_1
import com.awesomeapp.searchgroup.Activity796_2
import com.awesomeapp.searchgroup.Activity796_3
import com.awesomeapp.searchgroup.Fragment796_4
import com.awesomeapp.searchgroup.Repository796_5
import com.awesomeapp.listshare.Api772_6
import com.awesomeapp.calendarshare.Api764_6
import com.awesomeapp.fileshare.Api768_6
import com.awesomeapp.searchgroup.Api796_6

@Module
@InstallIn(SingletonComponent::class)
object Module_796 {
    @Provides
    @Singleton
    fun provideRepository796_5(
        api0: Api772_6 = Api772_6(),
        api1: Api764_6 = Api764_6(),
        api2: Api768_6 = Api768_6()
    ): Repository796_5 {
        return Repository796_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi796_6(): Api796_6 {
        return Api796_6()
    }
}