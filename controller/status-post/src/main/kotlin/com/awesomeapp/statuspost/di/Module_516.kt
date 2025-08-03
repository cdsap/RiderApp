package com.awesomeapp.statuspost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.statuspost.Viewmodel516_1
import com.awesomeapp.statuspost.Activity516_2
import com.awesomeapp.statuspost.Activity516_3
import com.awesomeapp.statuspost.Fragment516_4
import com.awesomeapp.statuspost.Repository516_5
import com.awesomeapp.mediacomment.Api488_6
import com.awesomeapp.notecomment.Api476_6
import com.awesomeapp.cartpost.Api496_6
import com.awesomeapp.contactpost.Api492_6
import com.awesomeapp.weathercomment.Api480_6
import com.awesomeapp.podcastcomment.Api484_6
import com.awesomeapp.statuspost.Api516_6

@Module
@InstallIn(SingletonComponent::class)
object Module_516 {
    @Provides
    @Singleton
    fun provideRepository516_5(
        api0: Api488_6 = Api488_6(),
        api1: Api476_6 = Api476_6(),
        api2: Api496_6 = Api496_6(),
        api3: Api492_6 = Api492_6(),
        api4: Api480_6 = Api480_6(),
        api5: Api484_6 = Api484_6()
    ): Repository516_5 {
        return Repository516_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi516_6(): Api516_6 {
        return Api516_6()
    }
}