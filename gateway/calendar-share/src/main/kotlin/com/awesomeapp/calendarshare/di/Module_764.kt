package com.awesomeapp.calendarshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.calendarshare.Viewmodel764_1
import com.awesomeapp.calendarshare.Activity764_2
import com.awesomeapp.calendarshare.Activity764_3
import com.awesomeapp.calendarshare.Fragment764_4
import com.awesomeapp.calendarshare.Repository764_5
import com.awesomeapp.pushshare.Api736_6
import com.awesomeapp.checkoutshare.Api740_6
import com.awesomeapp.articlesync.Api728_6
import com.awesomeapp.locationshare.Api748_6
import com.awesomeapp.calendarshare.Api764_6

@Module
@InstallIn(SingletonComponent::class)
object Module_764 {
    @Provides
    @Singleton
    fun provideRepository764_5(
        api0: Api736_6 = Api736_6(),
        api1: Api740_6 = Api740_6(),
        api2: Api728_6 = Api728_6(),
        api3: Api748_6 = Api748_6()
    ): Repository764_5 {
        return Repository764_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi764_6(): Api764_6 {
        return Api764_6()
    }
}