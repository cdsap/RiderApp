package com.awesomeapp.articlepost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.articlepost.Viewmodel532_1
import com.awesomeapp.articlepost.Activity532_2
import com.awesomeapp.articlepost.Activity532_3
import com.awesomeapp.articlepost.Fragment532_4
import com.awesomeapp.articlepost.Repository532_5
import com.awesomeapp.sessionpost.Api512_6
import com.awesomeapp.messagepost.Api508_6
import com.awesomeapp.statuspost.Api516_6
import com.awesomeapp.eventpost.Api520_6
import com.awesomeapp.documentpost.Api524_6
import com.awesomeapp.networkpost.Api504_6
import com.awesomeapp.articlepost.Api532_6

@Module
@InstallIn(SingletonComponent::class)
object Module_532 {
    @Provides
    @Singleton
    fun provideRepository532_5(
        api0: Api512_6 = Api512_6(),
        api1: Api508_6 = Api508_6(),
        api2: Api516_6 = Api516_6(),
        api3: Api520_6 = Api520_6(),
        api4: Api524_6 = Api524_6(),
        api5: Api504_6 = Api504_6()
    ): Repository532_5 {
        return Repository532_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi532_6(): Api532_6 {
        return Api532_6()
    }
}