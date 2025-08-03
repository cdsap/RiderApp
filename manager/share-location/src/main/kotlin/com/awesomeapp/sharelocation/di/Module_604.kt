package com.awesomeapp.sharelocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.sharelocation.Viewmodel604_1
import com.awesomeapp.sharelocation.Activity604_2
import com.awesomeapp.sharelocation.Activity604_3
import com.awesomeapp.sharelocation.Fragment604_4
import com.awesomeapp.sharelocation.Repository604_5
import com.awesomeapp.photosearch.Api584_6
import com.awesomeapp.sharelocation.Api604_6

@Module
@InstallIn(SingletonComponent::class)
object Module_604 {
    @Provides
    @Singleton
    fun provideRepository604_5(
        api0: Api584_6 = Api584_6()
    ): Repository604_5 {
        return Repository604_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi604_6(): Api604_6 {
        return Api604_6()
    }
}