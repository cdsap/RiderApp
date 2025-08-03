package com.awesomeapp.cartsync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.cartsync.Viewmodel692_1
import com.awesomeapp.cartsync.Activity692_2
import com.awesomeapp.cartsync.Activity692_3
import com.awesomeapp.cartsync.Fragment692_4
import com.awesomeapp.cartsync.Repository692_5
import com.awesomeapp.metricnetwork.Api664_6
import com.awesomeapp.analyticsnetwork.Api660_6
import com.awesomeapp.cartsync.Api692_6

@Module
@InstallIn(SingletonComponent::class)
object Module_692 {
    @Provides
    @Singleton
    fun provideRepository692_5(
        api0: Api664_6 = Api664_6(),
        api1: Api660_6 = Api660_6()
    ): Repository692_5 {
        return Repository692_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi692_6(): Api692_6 {
        return Api692_6()
    }
}