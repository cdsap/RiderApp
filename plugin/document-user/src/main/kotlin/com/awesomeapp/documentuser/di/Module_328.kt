package com.awesomeapp.documentuser.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.documentuser.Viewmodel328_1
import com.awesomeapp.documentuser.Activity328_2
import com.awesomeapp.documentuser.Activity328_3
import com.awesomeapp.documentuser.Fragment328_4
import com.awesomeapp.documentuser.Repository328_5
import com.awesomeapp.sessionuser.Api316_6
import com.awesomeapp.networkuser.Api308_6
import com.awesomeapp.documentuser.Api328_6

@Module
@InstallIn(SingletonComponent::class)
object Module_328 {
    @Provides
    @Singleton
    fun provideRepository328_5(
        api0: Api316_6 = Api316_6(),
        api1: Api308_6 = Api308_6()
    ): Repository328_5 {
        return Repository328_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi328_6(): Api328_6 {
        return Api328_6()
    }
}