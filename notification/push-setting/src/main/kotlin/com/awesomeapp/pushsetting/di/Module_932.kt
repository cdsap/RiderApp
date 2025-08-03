package com.awesomeapp.pushsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.pushsetting.Viewmodel932_1
import com.awesomeapp.pushsetting.Activity932_2
import com.awesomeapp.pushsetting.Activity932_3
import com.awesomeapp.pushsetting.Fragment932_4
import com.awesomeapp.pushsetting.Repository932_5
import com.awesomeapp.articlenotification.Api924_6
import com.awesomeapp.sessionnotification.Api904_6
import com.awesomeapp.statusnotification.Api908_6
import com.awesomeapp.eventnotification.Api912_6
import com.awesomeapp.mapnotification.Api920_6
import com.awesomeapp.documentnotification.Api916_6
import com.awesomeapp.pushsetting.Api932_6

@Module
@InstallIn(SingletonComponent::class)
object Module_932 {
    @Provides
    @Singleton
    fun provideRepository932_5(
        api0: Api924_6 = Api924_6(),
        api1: Api904_6 = Api904_6(),
        api2: Api908_6 = Api908_6(),
        api3: Api912_6 = Api912_6(),
        api4: Api920_6 = Api920_6(),
        api5: Api916_6 = Api916_6()
    ): Repository932_5 {
        return Repository932_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi932_6(): Api932_6 {
        return Api932_6()
    }
}