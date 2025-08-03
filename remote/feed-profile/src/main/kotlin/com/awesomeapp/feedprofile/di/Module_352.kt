package com.awesomeapp.feedprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedprofile.Viewmodel352_1
import com.awesomeapp.feedprofile.Activity352_2
import com.awesomeapp.feedprofile.Activity352_3
import com.awesomeapp.feedprofile.Fragment352_4
import com.awesomeapp.feedprofile.Repository352_5
import com.awesomeapp.pushprofile.Api344_6
import com.awesomeapp.galleryuser.Api340_6
import com.awesomeapp.documentuser.Api328_6
import com.awesomeapp.feedprofile.Api352_6

@Module
@InstallIn(SingletonComponent::class)
object Module_352 {
    @Provides
    @Singleton
    fun provideRepository352_5(
        api0: Api344_6 = Api344_6(),
        api1: Api340_6 = Api340_6(),
        api2: Api328_6 = Api328_6()
    ): Repository352_5 {
        return Repository352_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi352_6(): Api352_6 {
        return Api352_6()
    }
}