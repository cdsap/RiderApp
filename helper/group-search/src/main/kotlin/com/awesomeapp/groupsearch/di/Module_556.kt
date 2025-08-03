package com.awesomeapp.groupsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.groupsearch.Viewmodel556_1
import com.awesomeapp.groupsearch.Activity556_2
import com.awesomeapp.groupsearch.Activity556_3
import com.awesomeapp.groupsearch.Fragment556_4
import com.awesomeapp.groupsearch.Repository556_5
import com.awesomeapp.articlepost.Api532_6
import com.awesomeapp.groupsearch.Api556_6

@Module
@InstallIn(SingletonComponent::class)
object Module_556 {
    @Provides
    @Singleton
    fun provideRepository556_5(
        api0: Api532_6 = Api532_6()
    ): Repository556_5 {
        return Repository556_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi556_6(): Api556_6 {
        return Api556_6()
    }
}