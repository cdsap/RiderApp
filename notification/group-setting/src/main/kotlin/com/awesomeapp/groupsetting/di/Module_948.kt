package com.awesomeapp.groupsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.groupsetting.Viewmodel948_1
import com.awesomeapp.groupsetting.Activity948_2
import com.awesomeapp.groupsetting.Activity948_3
import com.awesomeapp.groupsetting.Fragment948_4
import com.awesomeapp.groupsetting.Repository948_5
import com.awesomeapp.articlenotification.Api924_6
import com.awesomeapp.eventnotification.Api912_6
import com.awesomeapp.sessionnotification.Api904_6
import com.awesomeapp.documentnotification.Api916_6
import com.awesomeapp.groupsetting.Api948_6

@Module
@InstallIn(SingletonComponent::class)
object Module_948 {
    @Provides
    @Singleton
    fun provideRepository948_5(
        api0: Api924_6 = Api924_6(),
        api1: Api912_6 = Api912_6(),
        api2: Api904_6 = Api904_6(),
        api3: Api916_6 = Api916_6()
    ): Repository948_5 {
        return Repository948_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi948_6(): Api948_6 {
        return Api948_6()
    }
}