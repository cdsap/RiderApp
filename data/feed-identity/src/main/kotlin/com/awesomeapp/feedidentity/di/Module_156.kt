package com.awesomeapp.feedidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedidentity.Viewmodel156_1
import com.awesomeapp.feedidentity.Activity156_2
import com.awesomeapp.feedidentity.Activity156_3
import com.awesomeapp.feedidentity.Fragment156_4
import com.awesomeapp.feedidentity.Repository156_5
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.feedidentity.Api156_6

@Module
@InstallIn(SingletonComponent::class)
object Module_156 {
    @Provides
    @Singleton
    fun provideRepository156_5(
        api0: Api148_6 = Api148_6(),
        api1: Api144_6 = Api144_6(),
        api2: Api128_6 = Api128_6(),
        api3: Api136_6 = Api136_6(),
        api4: Api132_6 = Api132_6(),
        api5: Api140_6 = Api140_6()
    ): Repository156_5 {
        return Repository156_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi156_6(): Api156_6 {
        return Api156_6()
    }
}