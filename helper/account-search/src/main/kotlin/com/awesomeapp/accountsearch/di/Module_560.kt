package com.awesomeapp.accountsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.accountsearch.Viewmodel560_1
import com.awesomeapp.accountsearch.Activity560_2
import com.awesomeapp.accountsearch.Activity560_3
import com.awesomeapp.accountsearch.Fragment560_4
import com.awesomeapp.accountsearch.Repository560_5
import com.awesomeapp.accountsearch.Api560_6

@Module
@InstallIn(SingletonComponent::class)
object Module_560 {
    @Provides
    @Singleton
    fun provideRepository560_5(): Repository560_5 {
        return Repository560_5()
    }

    @Provides
    @Singleton
    fun provideApi560_6(): Api560_6 {
        return Api560_6()
    }
}