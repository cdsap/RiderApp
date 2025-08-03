package com.awesomeapp.settingaccount.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.settingaccount.Viewmodel1000_1
import com.awesomeapp.settingaccount.Activity1000_2
import com.awesomeapp.settingaccount.Activity1000_3
import com.awesomeapp.settingaccount.Fragment1000_4
import com.awesomeapp.settingaccount.Repository1000_5
import com.awesomeapp.calendarsetting.Api960_6
import com.awesomeapp.accountsetting.Api952_6
import com.awesomeapp.settingaccount.Api1000_6

@Module
@InstallIn(SingletonComponent::class)
object Module_1000 {
    @Provides
    @Singleton
    fun provideRepository1000_5(
        api0: Api960_6 = Api960_6(),
        api1: Api952_6 = Api952_6()
    ): Repository1000_5 {
        return Repository1000_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi1000_6(): Api1000_6 {
        return Api1000_6()
    }
}