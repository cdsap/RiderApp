package com.awesomeapp.logprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logprofile.Viewmodel368_1
import com.awesomeapp.logprofile.Activity368_2
import com.awesomeapp.logprofile.Activity368_3
import com.awesomeapp.logprofile.Fragment368_4
import com.awesomeapp.logprofile.Repository368_5
import com.awesomeapp.pushprofile.Api344_6
import com.awesomeapp.galleryuser.Api340_6
import com.awesomeapp.logprofile.Api368_6

@Module
@InstallIn(SingletonComponent::class)
object Module_368 {
    @Provides
    @Singleton
    fun provideRepository368_5(
        api0: Api344_6 = Api344_6(),
        api1: Api340_6 = Api340_6()
    ): Repository368_5 {
        return Repository368_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi368_6(): Api368_6 {
        return Api368_6()
    }
}