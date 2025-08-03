package com.awesomeapp.searchaccount.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.searchaccount.Viewmodel992_1
import com.awesomeapp.searchaccount.Activity992_2
import com.awesomeapp.searchaccount.Activity992_3
import com.awesomeapp.searchaccount.Fragment992_4
import com.awesomeapp.searchaccount.Repository992_5
import com.awesomeapp.filesetting.Api964_6
import com.awesomeapp.newssetting.Api972_6
import com.awesomeapp.listsetting.Api968_6
import com.awesomeapp.calendarsetting.Api960_6
import com.awesomeapp.accountsetting.Api952_6
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.searchaccount.Api992_6

@Module
@InstallIn(SingletonComponent::class)
object Module_992 {
    @Provides
    @Singleton
    fun provideRepository992_5(
        api0: Api964_6 = Api964_6(),
        api1: Api972_6 = Api972_6(),
        api2: Api968_6 = Api968_6(),
        api3: Api960_6 = Api960_6(),
        api4: Api952_6 = Api952_6(),
        api5: Api956_6 = Api956_6()
    ): Repository992_5 {
        return Repository992_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi992_6(): Api992_6 {
        return Api992_6()
    }
}