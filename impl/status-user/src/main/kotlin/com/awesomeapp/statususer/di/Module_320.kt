package com.awesomeapp.statususer.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.statususer.Viewmodel320_1
import com.awesomeapp.statususer.Activity320_2
import com.awesomeapp.statususer.Activity320_3
import com.awesomeapp.statususer.Fragment320_4
import com.awesomeapp.statususer.Repository320_5
import com.awesomeapp.alarmcart.Api276_6
import com.awesomeapp.cartuser.Api300_6
import com.awesomeapp.podcastcart.Api288_6
import com.awesomeapp.contactuser.Api296_6
import com.awesomeapp.statususer.Api320_6

@Module
@InstallIn(SingletonComponent::class)
object Module_320 {
    @Provides
    @Singleton
    fun provideRepository320_5(
        api0: Api276_6 = Api276_6(),
        api1: Api300_6 = Api300_6(),
        api2: Api288_6 = Api288_6(),
        api3: Api296_6 = Api296_6()
    ): Repository320_5 {
        return Repository320_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi320_6(): Api320_6 {
        return Api320_6()
    }
}