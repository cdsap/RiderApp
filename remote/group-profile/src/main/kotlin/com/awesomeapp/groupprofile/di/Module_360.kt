package com.awesomeapp.groupprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.groupprofile.Viewmodel360_1
import com.awesomeapp.groupprofile.Activity360_2
import com.awesomeapp.groupprofile.Activity360_3
import com.awesomeapp.groupprofile.Fragment360_4
import com.awesomeapp.groupprofile.Repository360_5
import com.awesomeapp.documentuser.Api328_6
import com.awesomeapp.articleuser.Api336_6
import com.awesomeapp.galleryuser.Api340_6
import com.awesomeapp.pushprofile.Api344_6
import com.awesomeapp.mapuser.Api332_6
import com.awesomeapp.groupprofile.Api360_6

@Module
@InstallIn(SingletonComponent::class)
object Module_360 {
    @Provides
    @Singleton
    fun provideRepository360_5(
        api0: Api328_6 = Api328_6(),
        api1: Api336_6 = Api336_6(),
        api2: Api340_6 = Api340_6(),
        api3: Api344_6 = Api344_6(),
        api4: Api332_6 = Api332_6()
    ): Repository360_5 {
        return Repository360_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi360_6(): Api360_6 {
        return Api360_6()
    }
}