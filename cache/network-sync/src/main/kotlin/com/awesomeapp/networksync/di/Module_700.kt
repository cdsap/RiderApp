package com.awesomeapp.networksync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.networksync.Viewmodel700_1
import com.awesomeapp.networksync.Activity700_2
import com.awesomeapp.networksync.Activity700_3
import com.awesomeapp.networksync.Fragment700_4
import com.awesomeapp.networksync.Repository700_5
import com.awesomeapp.notenetwork.Api672_6
import com.awesomeapp.networksync.Api700_6

@Module
@InstallIn(SingletonComponent::class)
object Module_700 {
    @Provides
    @Singleton
    fun provideRepository700_5(
        api0: Api672_6 = Api672_6()
    ): Repository700_5 {
        return Repository700_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi700_6(): Api700_6 {
        return Api700_6()
    }
}