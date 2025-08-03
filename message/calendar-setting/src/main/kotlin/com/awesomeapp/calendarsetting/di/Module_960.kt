package com.awesomeapp.calendarsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.calendarsetting.Viewmodel960_1
import com.awesomeapp.calendarsetting.Activity960_2
import com.awesomeapp.calendarsetting.Activity960_3
import com.awesomeapp.calendarsetting.Fragment960_4
import com.awesomeapp.calendarsetting.Repository960_5
import com.awesomeapp.gallerynotification.Api928_6
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.feedsetting.Api940_6
import com.awesomeapp.checkoutsetting.Api936_6
import com.awesomeapp.pushsetting.Api932_6
import com.awesomeapp.locationsetting.Api944_6
import com.awesomeapp.calendarsetting.Api960_6

@Module
@InstallIn(SingletonComponent::class)
object Module_960 {
    @Provides
    @Singleton
    fun provideRepository960_5(
        api0: Api928_6 = Api928_6(),
        api1: Api948_6 = Api948_6(),
        api2: Api940_6 = Api940_6(),
        api3: Api936_6 = Api936_6(),
        api4: Api932_6 = Api932_6(),
        api5: Api944_6 = Api944_6()
    ): Repository960_5 {
        return Repository960_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi960_6(): Api960_6 {
        return Api960_6()
    }
}