package com.awesomeapp.loginnetwork.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.loginnetwork.Viewmodel640_1
import com.awesomeapp.loginnetwork.Activity640_2
import com.awesomeapp.loginnetwork.Activity640_3
import com.awesomeapp.loginnetwork.Fragment640_4
import com.awesomeapp.loginnetwork.Repository640_5
import com.awesomeapp.settinglocation.Api608_6
import com.awesomeapp.reportlocation.Api612_6
import com.awesomeapp.todolocation.Api624_6
import com.awesomeapp.loginnetwork.Api640_6

@Module
@InstallIn(SingletonComponent::class)
object Module_640 {
    @Provides
    @Singleton
    fun provideRepository640_5(
        api0: Api608_6 = Api608_6(),
        api1: Api612_6 = Api612_6(),
        api2: Api624_6 = Api624_6()
    ): Repository640_5 {
        return Repository640_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi640_6(): Api640_6 {
        return Api640_6()
    }
}