package com.awesomeapp.mappost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.mappost.Viewmodel528_1
import com.awesomeapp.mappost.Activity528_2
import com.awesomeapp.mappost.Activity528_3
import com.awesomeapp.mappost.Fragment528_4
import com.awesomeapp.mappost.Repository528_5
import com.awesomeapp.statuspost.Api516_6
import com.awesomeapp.mappost.Api528_6

@Module
@InstallIn(SingletonComponent::class)
object Module_528 {
    @Provides
    @Singleton
    fun provideRepository528_5(
        api0: Api516_6 = Api516_6()
    ): Repository528_5 {
        return Repository528_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi528_6(): Api528_6 {
        return Api528_6()
    }
}