package com.awesomeapp.articleuser.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.articleuser.Viewmodel336_1
import com.awesomeapp.articleuser.Activity336_2
import com.awesomeapp.articleuser.Activity336_3
import com.awesomeapp.articleuser.Fragment336_4
import com.awesomeapp.articleuser.Repository336_5
import com.awesomeapp.statususer.Api320_6
import com.awesomeapp.sessionuser.Api316_6
import com.awesomeapp.commentuser.Api304_6
import com.awesomeapp.messageuser.Api312_6
import com.awesomeapp.networkuser.Api308_6
import com.awesomeapp.eventuser.Api324_6
import com.awesomeapp.articleuser.Api336_6

@Module
@InstallIn(SingletonComponent::class)
object Module_336 {
    @Provides
    @Singleton
    fun provideRepository336_5(
        api0: Api320_6 = Api320_6(),
        api1: Api316_6 = Api316_6(),
        api2: Api304_6 = Api304_6(),
        api3: Api312_6 = Api312_6(),
        api4: Api308_6 = Api308_6(),
        api5: Api324_6 = Api324_6()
    ): Repository336_5 {
        return Repository336_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi336_6(): Api336_6 {
        return Api336_6()
    }
}