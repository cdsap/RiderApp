package com.awesomeapp.gallerypost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.gallerypost.Viewmodel536_1
import com.awesomeapp.gallerypost.Activity536_2
import com.awesomeapp.gallerypost.Activity536_3
import com.awesomeapp.gallerypost.Fragment536_4
import com.awesomeapp.gallerypost.Repository536_5
import com.awesomeapp.statuspost.Api516_6
import com.awesomeapp.sessionpost.Api512_6
import com.awesomeapp.documentpost.Api524_6
import com.awesomeapp.networkpost.Api504_6
import com.awesomeapp.eventpost.Api520_6
import com.awesomeapp.gallerypost.Api536_6

@Module
@InstallIn(SingletonComponent::class)
object Module_536 {
    @Provides
    @Singleton
    fun provideRepository536_5(
        api0: Api516_6 = Api516_6(),
        api1: Api512_6 = Api512_6(),
        api2: Api524_6 = Api524_6(),
        api3: Api504_6 = Api504_6(),
        api4: Api520_6 = Api520_6()
    ): Repository536_5 {
        return Repository536_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi536_6(): Api536_6 {
        return Api536_6()
    }
}