package com.awesomeapp.eventpost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.eventpost.Viewmodel520_1
import com.awesomeapp.eventpost.Activity520_2
import com.awesomeapp.eventpost.Activity520_3
import com.awesomeapp.eventpost.Fragment520_4
import com.awesomeapp.eventpost.Repository520_5
import com.awesomeapp.cartpost.Api496_6
import com.awesomeapp.mediacomment.Api488_6
import com.awesomeapp.weathercomment.Api480_6
import com.awesomeapp.contactpost.Api492_6
import com.awesomeapp.eventpost.Api520_6

@Module
@InstallIn(SingletonComponent::class)
object Module_520 {
    @Provides
    @Singleton
    fun provideRepository520_5(
        api0: Api496_6 = Api496_6(),
        api1: Api488_6 = Api488_6(),
        api2: Api480_6 = Api480_6(),
        api3: Api492_6 = Api492_6()
    ): Repository520_5 {
        return Repository520_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi520_6(): Api520_6 {
        return Api520_6()
    }
}