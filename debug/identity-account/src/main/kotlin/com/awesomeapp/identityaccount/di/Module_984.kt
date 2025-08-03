package com.awesomeapp.identityaccount.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.identityaccount.Viewmodel984_1
import com.awesomeapp.identityaccount.Activity984_2
import com.awesomeapp.identityaccount.Activity984_3
import com.awesomeapp.identityaccount.Fragment984_4
import com.awesomeapp.identityaccount.Repository984_5
import com.awesomeapp.newssetting.Api972_6
import com.awesomeapp.listsetting.Api968_6
import com.awesomeapp.filesetting.Api964_6
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.calendarsetting.Api960_6
import com.awesomeapp.identityaccount.Api984_6

@Module
@InstallIn(SingletonComponent::class)
object Module_984 {
    @Provides
    @Singleton
    fun provideRepository984_5(
        api0: Api972_6 = Api972_6(),
        api1: Api968_6 = Api968_6(),
        api2: Api964_6 = Api964_6(),
        api3: Api956_6 = Api956_6(),
        api4: Api960_6 = Api960_6()
    ): Repository984_5 {
        return Repository984_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi984_6(): Api984_6 {
        return Api984_6()
    }
}