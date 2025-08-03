package com.awesomeapp.sharegroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.sharegroup.Viewmodel800_1
import com.awesomeapp.sharegroup.Activity800_2
import com.awesomeapp.sharegroup.Activity800_3
import com.awesomeapp.sharegroup.Fragment800_4
import com.awesomeapp.sharegroup.Repository800_5
import com.awesomeapp.groupshare.Api752_6
import com.awesomeapp.accountshare.Api756_6
import com.awesomeapp.fileshare.Api768_6
import com.awesomeapp.logshare.Api760_6
import com.awesomeapp.listshare.Api772_6
import com.awesomeapp.calendarshare.Api764_6
import com.awesomeapp.sharegroup.Api800_6

@Module
@InstallIn(SingletonComponent::class)
object Module_800 {
    @Provides
    @Singleton
    fun provideRepository800_5(
        api0: Api752_6 = Api752_6(),
        api1: Api756_6 = Api756_6(),
        api2: Api768_6 = Api768_6(),
        api3: Api760_6 = Api760_6(),
        api4: Api772_6 = Api772_6(),
        api5: Api764_6 = Api764_6()
    ): Repository800_5 {
        return Repository800_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi800_6(): Api800_6 {
        return Api800_6()
    }
}