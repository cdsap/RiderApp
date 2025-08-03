package com.awesomeapp.newsprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.newsprofile.Viewmodel384_1
import com.awesomeapp.newsprofile.Activity384_2
import com.awesomeapp.newsprofile.Activity384_3
import com.awesomeapp.newsprofile.Fragment384_4
import com.awesomeapp.newsprofile.Repository384_5
import com.awesomeapp.logprofile.Api368_6
import com.awesomeapp.newsprofile.Api384_6

@Module
@InstallIn(SingletonComponent::class)
object Module_384 {
    @Provides
    @Singleton
    fun provideRepository384_5(
        api0: Api368_6 = Api368_6()
    ): Repository384_5 {
        return Repository384_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi384_6(): Api384_6 {
        return Api384_6()
    }
}