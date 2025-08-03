package com.awesomeapp.reportgroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.reportgroup.Viewmodel808_1
import com.awesomeapp.reportgroup.Activity808_2
import com.awesomeapp.reportgroup.Activity808_3
import com.awesomeapp.reportgroup.Fragment808_4
import com.awesomeapp.reportgroup.Repository808_5
import com.awesomeapp.identitygroup.Api788_6
import com.awesomeapp.searchgroup.Api796_6
import com.awesomeapp.sharegroup.Api800_6
import com.awesomeapp.reportgroup.Api808_6

@Module
@InstallIn(SingletonComponent::class)
object Module_808 {
    @Provides
    @Singleton
    fun provideRepository808_5(
        api0: Api788_6 = Api788_6(),
        api1: Api796_6 = Api796_6(),
        api2: Api800_6 = Api800_6()
    ): Repository808_5 {
        return Repository808_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi808_6(): Api808_6 {
        return Api808_6()
    }
}