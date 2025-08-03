package com.awesomeapp.sessionpost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.sessionpost.Viewmodel512_1
import com.awesomeapp.sessionpost.Activity512_2
import com.awesomeapp.sessionpost.Activity512_3
import com.awesomeapp.sessionpost.Fragment512_4
import com.awesomeapp.sessionpost.Repository512_5
import com.awesomeapp.notecomment.Api476_6
import com.awesomeapp.contactpost.Api492_6
import com.awesomeapp.podcastcomment.Api484_6
import com.awesomeapp.cartpost.Api496_6
import com.awesomeapp.sessionpost.Api512_6

@Module
@InstallIn(SingletonComponent::class)
object Module_512 {
    @Provides
    @Singleton
    fun provideRepository512_5(
        api0: Api476_6 = Api476_6(),
        api1: Api492_6 = Api492_6(),
        api2: Api484_6 = Api484_6(),
        api3: Api496_6 = Api496_6()
    ): Repository512_5 {
        return Repository512_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi512_6(): Api512_6 {
        return Api512_6()
    }
}