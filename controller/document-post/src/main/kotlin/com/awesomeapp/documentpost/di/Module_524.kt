package com.awesomeapp.documentpost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.documentpost.Viewmodel524_1
import com.awesomeapp.documentpost.Activity524_2
import com.awesomeapp.documentpost.Activity524_3
import com.awesomeapp.documentpost.Fragment524_4
import com.awesomeapp.documentpost.Repository524_5
import com.awesomeapp.podcastcomment.Api484_6
import com.awesomeapp.contactpost.Api492_6
import com.awesomeapp.documentpost.Api524_6

@Module
@InstallIn(SingletonComponent::class)
object Module_524 {
    @Provides
    @Singleton
    fun provideRepository524_5(
        api0: Api484_6 = Api484_6(),
        api1: Api492_6 = Api492_6()
    ): Repository524_5 {
        return Repository524_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi524_6(): Api524_6 {
        return Api524_6()
    }
}