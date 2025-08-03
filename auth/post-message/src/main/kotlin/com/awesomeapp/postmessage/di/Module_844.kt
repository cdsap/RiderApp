package com.awesomeapp.postmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.postmessage.Viewmodel844_1
import com.awesomeapp.postmessage.Activity844_2
import com.awesomeapp.postmessage.Activity844_3
import com.awesomeapp.postmessage.Fragment844_4
import com.awesomeapp.postmessage.Repository844_5
import com.awesomeapp.settinggroup.Api804_6
import com.awesomeapp.timergroup.Api816_6
import com.awesomeapp.todogroup.Api820_6
import com.awesomeapp.taskgroup.Api812_6
import com.awesomeapp.reportgroup.Api808_6
import com.awesomeapp.postmessage.Api844_6

@Module
@InstallIn(SingletonComponent::class)
object Module_844 {
    @Provides
    @Singleton
    fun provideRepository844_5(
        api0: Api804_6 = Api804_6(),
        api1: Api816_6 = Api816_6(),
        api2: Api820_6 = Api820_6(),
        api3: Api812_6 = Api812_6(),
        api4: Api808_6 = Api808_6()
    ): Repository844_5 {
        return Repository844_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi844_6(): Api844_6 {
        return Api844_6()
    }
}