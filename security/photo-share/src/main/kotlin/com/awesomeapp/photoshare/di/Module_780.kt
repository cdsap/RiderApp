package com.awesomeapp.photoshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.photoshare.Viewmodel780_1
import com.awesomeapp.photoshare.Activity780_2
import com.awesomeapp.photoshare.Activity780_3
import com.awesomeapp.photoshare.Fragment780_4
import com.awesomeapp.photoshare.Repository780_5
import com.awesomeapp.logshare.Api760_6
import com.awesomeapp.groupshare.Api752_6
import com.awesomeapp.photoshare.Api780_6

@Module
@InstallIn(SingletonComponent::class)
object Module_780 {
    @Provides
    @Singleton
    fun provideRepository780_5(
        api0: Api760_6 = Api760_6(),
        api1: Api752_6 = Api752_6()
    ): Repository780_5 {
        return Repository780_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi780_6(): Api780_6 {
        return Api780_6()
    }
}