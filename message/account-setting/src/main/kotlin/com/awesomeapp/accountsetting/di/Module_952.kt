package com.awesomeapp.accountsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.accountsetting.Viewmodel952_1
import com.awesomeapp.accountsetting.Activity952_2
import com.awesomeapp.accountsetting.Activity952_3
import com.awesomeapp.accountsetting.Fragment952_4
import com.awesomeapp.accountsetting.Repository952_5
import com.awesomeapp.locationsetting.Api944_6
import com.awesomeapp.pushsetting.Api932_6
import com.awesomeapp.checkoutsetting.Api936_6
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.feedsetting.Api940_6
import com.awesomeapp.accountsetting.Api952_6

@Module
@InstallIn(SingletonComponent::class)
object Module_952 {
    @Provides
    @Singleton
    fun provideRepository952_5(
        api0: Api944_6 = Api944_6(),
        api1: Api932_6 = Api932_6(),
        api2: Api936_6 = Api936_6(),
        api3: Api948_6 = Api948_6(),
        api4: Api940_6 = Api940_6()
    ): Repository952_5 {
        return Repository952_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi952_6(): Api952_6 {
        return Api952_6()
    }
}