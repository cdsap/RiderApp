package com.awesomeapp.cartpost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.cartpost.Viewmodel496_1
import com.awesomeapp.cartpost.Activity496_2
import com.awesomeapp.cartpost.Activity496_3
import com.awesomeapp.cartpost.Fragment496_4
import com.awesomeapp.cartpost.Repository496_5
import com.awesomeapp.alarmcomment.Api472_6
import com.awesomeapp.analyticscomment.Api464_6
import com.awesomeapp.postcomment.Api452_6
import com.awesomeapp.metriccomment.Api468_6
import com.awesomeapp.synccomment.Api456_6
import com.awesomeapp.cartpost.Api496_6

@Module
@InstallIn(SingletonComponent::class)
object Module_496 {
    @Provides
    @Singleton
    fun provideRepository496_5(
        api0: Api472_6 = Api472_6(),
        api1: Api464_6 = Api464_6(),
        api2: Api452_6 = Api452_6(),
        api3: Api468_6 = Api468_6(),
        api4: Api456_6 = Api456_6()
    ): Repository496_5 {
        return Repository496_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi496_6(): Api496_6 {
        return Api496_6()
    }
}