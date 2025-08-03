package com.awesomeapp.locationprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.locationprofile.Viewmodel356_1
import com.awesomeapp.locationprofile.Activity356_2
import com.awesomeapp.locationprofile.Activity356_3
import com.awesomeapp.locationprofile.Fragment356_4
import com.awesomeapp.locationprofile.Repository356_5
import com.awesomeapp.mapuser.Api332_6
import com.awesomeapp.checkoutprofile.Api348_6
import com.awesomeapp.articleuser.Api336_6
import com.awesomeapp.galleryuser.Api340_6
import com.awesomeapp.locationprofile.Api356_6

@Module
@InstallIn(SingletonComponent::class)
object Module_356 {
    @Provides
    @Singleton
    fun provideRepository356_5(
        api0: Api332_6 = Api332_6(),
        api1: Api348_6 = Api348_6(),
        api2: Api336_6 = Api336_6(),
        api3: Api340_6 = Api340_6()
    ): Repository356_5 {
        return Repository356_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi356_6(): Api356_6 {
        return Api356_6()
    }
}