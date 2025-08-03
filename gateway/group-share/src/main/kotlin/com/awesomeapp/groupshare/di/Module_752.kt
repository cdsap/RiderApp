package com.awesomeapp.groupshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.groupshare.Viewmodel752_1
import com.awesomeapp.groupshare.Activity752_2
import com.awesomeapp.groupshare.Activity752_3
import com.awesomeapp.groupshare.Fragment752_4
import com.awesomeapp.groupshare.Repository752_5
import com.awesomeapp.articlesync.Api728_6
import com.awesomeapp.feedshare.Api744_6
import com.awesomeapp.groupshare.Api752_6

@Module
@InstallIn(SingletonComponent::class)
object Module_752 {
    @Provides
    @Singleton
    fun provideRepository752_5(
        api0: Api728_6 = Api728_6(),
        api1: Api744_6 = Api744_6()
    ): Repository752_5 {
        return Repository752_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi752_6(): Api752_6 {
        return Api752_6()
    }
}