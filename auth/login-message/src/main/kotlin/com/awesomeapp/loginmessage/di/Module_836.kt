package com.awesomeapp.loginmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.loginmessage.Viewmodel836_1
import com.awesomeapp.loginmessage.Activity836_2
import com.awesomeapp.loginmessage.Activity836_3
import com.awesomeapp.loginmessage.Fragment836_4
import com.awesomeapp.loginmessage.Repository836_5
import com.awesomeapp.taskgroup.Api812_6
import com.awesomeapp.forecastgroup.Api824_6
import com.awesomeapp.settinggroup.Api804_6
import com.awesomeapp.reportgroup.Api808_6
import com.awesomeapp.loginmessage.Api836_6

@Module
@InstallIn(SingletonComponent::class)
object Module_836 {
    @Provides
    @Singleton
    fun provideRepository836_5(
        api0: Api812_6 = Api812_6(),
        api1: Api824_6 = Api824_6(),
        api2: Api804_6 = Api804_6(),
        api3: Api808_6 = Api808_6()
    ): Repository836_5 {
        return Repository836_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi836_6(): Api836_6 {
        return Api836_6()
    }
}