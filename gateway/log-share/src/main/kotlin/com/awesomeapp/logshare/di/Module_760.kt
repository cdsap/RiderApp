package com.awesomeapp.logshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logshare.Viewmodel760_1
import com.awesomeapp.logshare.Activity760_2
import com.awesomeapp.logshare.Activity760_3
import com.awesomeapp.logshare.Fragment760_4
import com.awesomeapp.logshare.Repository760_5
import com.awesomeapp.articlesync.Api728_6
import com.awesomeapp.feedshare.Api744_6
import com.awesomeapp.locationshare.Api748_6
import com.awesomeapp.logshare.Api760_6

@Module
@InstallIn(SingletonComponent::class)
object Module_760 {
    @Provides
    @Singleton
    fun provideRepository760_5(
        api0: Api728_6 = Api728_6(),
        api1: Api744_6 = Api744_6(),
        api2: Api748_6 = Api748_6()
    ): Repository760_5 {
        return Repository760_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi760_6(): Api760_6 {
        return Api760_6()
    }
}