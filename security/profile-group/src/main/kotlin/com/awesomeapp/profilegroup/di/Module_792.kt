package com.awesomeapp.profilegroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.profilegroup.Viewmodel792_1
import com.awesomeapp.profilegroup.Activity792_2
import com.awesomeapp.profilegroup.Activity792_3
import com.awesomeapp.profilegroup.Fragment792_4
import com.awesomeapp.profilegroup.Repository792_5
import com.awesomeapp.groupshare.Api752_6
import com.awesomeapp.profilegroup.Api792_6

@Module
@InstallIn(SingletonComponent::class)
object Module_792 {
    @Provides
    @Singleton
    fun provideRepository792_5(
        api0: Api752_6 = Api752_6()
    ): Repository792_5 {
        return Repository792_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi792_6(): Api792_6 {
        return Api792_6()
    }
}