package com.awesomeapp.locationsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.locationsearch.Viewmodel552_1
import com.awesomeapp.locationsearch.Activity552_2
import com.awesomeapp.locationsearch.Activity552_3
import com.awesomeapp.locationsearch.Fragment552_4
import com.awesomeapp.locationsearch.Repository552_5
import com.awesomeapp.checkoutsearch.Api544_6
import com.awesomeapp.gallerypost.Api536_6
import com.awesomeapp.feedsearch.Api548_6
import com.awesomeapp.pushsearch.Api540_6
import com.awesomeapp.locationsearch.Api552_6

@Module
@InstallIn(SingletonComponent::class)
object Module_552 {
    @Provides
    @Singleton
    fun provideRepository552_5(
        api0: Api544_6 = Api544_6(),
        api1: Api536_6 = Api536_6(),
        api2: Api548_6 = Api548_6(),
        api3: Api540_6 = Api540_6()
    ): Repository552_5 {
        return Repository552_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi552_6(): Api552_6 {
        return Api552_6()
    }
}