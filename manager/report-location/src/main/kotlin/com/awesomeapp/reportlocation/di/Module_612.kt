package com.awesomeapp.reportlocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.reportlocation.Viewmodel612_1
import com.awesomeapp.reportlocation.Activity612_2
import com.awesomeapp.reportlocation.Activity612_3
import com.awesomeapp.reportlocation.Fragment612_4
import com.awesomeapp.reportlocation.Repository612_5
import com.awesomeapp.searchlocation.Api600_6
import com.awesomeapp.identitylocation.Api592_6
import com.awesomeapp.reportlocation.Api612_6

@Module
@InstallIn(SingletonComponent::class)
object Module_612 {
    @Provides
    @Singleton
    fun provideRepository612_5(
        api0: Api600_6 = Api600_6(),
        api1: Api592_6 = Api592_6()
    ): Repository612_5 {
        return Repository612_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi612_6(): Api612_6 {
        return Api612_6()
    }
}