package com.awesomeapp.listshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listshare.Viewmodel772_1
import com.awesomeapp.listshare.Activity772_2
import com.awesomeapp.listshare.Activity772_3
import com.awesomeapp.listshare.Fragment772_4
import com.awesomeapp.listshare.Repository772_5
import com.awesomeapp.checkoutshare.Api740_6
import com.awesomeapp.pushshare.Api736_6
import com.awesomeapp.locationshare.Api748_6
import com.awesomeapp.feedshare.Api744_6
import com.awesomeapp.gallerysync.Api732_6
import com.awesomeapp.articlesync.Api728_6
import com.awesomeapp.listshare.Api772_6

@Module
@InstallIn(SingletonComponent::class)
object Module_772 {
    @Provides
    @Singleton
    fun provideRepository772_5(
        api0: Api740_6 = Api740_6(),
        api1: Api736_6 = Api736_6(),
        api2: Api748_6 = Api748_6(),
        api3: Api744_6 = Api744_6(),
        api4: Api732_6 = Api732_6(),
        api5: Api728_6 = Api728_6()
    ): Repository772_5 {
        return Repository772_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi772_6(): Api772_6 {
        return Api772_6()
    }
}