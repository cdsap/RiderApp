package com.awesomeapp.locationsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.locationsetting.Viewmodel944_1
import com.awesomeapp.locationsetting.Activity944_2
import com.awesomeapp.locationsetting.Activity944_3
import com.awesomeapp.locationsetting.Fragment944_4
import com.awesomeapp.locationsetting.Repository944_5
import com.awesomeapp.sessionnotification.Api904_6
import com.awesomeapp.locationsetting.Api944_6

@Module
@InstallIn(SingletonComponent::class)
object Module_944 {
    @Provides
    @Singleton
    fun provideRepository944_5(
        api0: Api904_6 = Api904_6()
    ): Repository944_5 {
        return Repository944_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi944_6(): Api944_6 {
        return Api944_6()
    }
}