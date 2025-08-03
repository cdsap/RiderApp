package com.awesomeapp.identitylocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.identitylocation.Viewmodel592_1
import com.awesomeapp.identitylocation.Activity592_2
import com.awesomeapp.identitylocation.Activity592_3
import com.awesomeapp.identitylocation.Fragment592_4
import com.awesomeapp.identitylocation.Repository592_5
import com.awesomeapp.logsearch.Api564_6
import com.awesomeapp.locationsearch.Api552_6
import com.awesomeapp.identitylocation.Api592_6

@Module
@InstallIn(SingletonComponent::class)
object Module_592 {
    @Provides
    @Singleton
    fun provideRepository592_5(
        api0: Api564_6 = Api564_6(),
        api1: Api552_6 = Api552_6()
    ): Repository592_5 {
        return Repository592_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi592_6(): Api592_6 {
        return Api592_6()
    }
}