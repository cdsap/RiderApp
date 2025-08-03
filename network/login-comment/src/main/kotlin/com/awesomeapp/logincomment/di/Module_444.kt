package com.awesomeapp.logincomment.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logincomment.Viewmodel444_1
import com.awesomeapp.logincomment.Activity444_2
import com.awesomeapp.logincomment.Activity444_3
import com.awesomeapp.logincomment.Fragment444_4
import com.awesomeapp.logincomment.Repository444_5
import com.awesomeapp.timerfeed.Api424_6
import com.awesomeapp.taskfeed.Api420_6
import com.awesomeapp.reportfeed.Api416_6
import com.awesomeapp.searchfeed.Api404_6
import com.awesomeapp.sharefeed.Api408_6
import com.awesomeapp.logincomment.Api444_6

@Module
@InstallIn(SingletonComponent::class)
object Module_444 {
    @Provides
    @Singleton
    fun provideRepository444_5(
        api0: Api424_6 = Api424_6(),
        api1: Api420_6 = Api420_6(),
        api2: Api416_6 = Api416_6(),
        api3: Api404_6 = Api404_6(),
        api4: Api408_6 = Api408_6()
    ): Repository444_5 {
        return Repository444_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi444_6(): Api444_6 {
        return Api444_6()
    }
}