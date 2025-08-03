package com.awesomeapp.todolocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.todolocation.Viewmodel624_1
import com.awesomeapp.todolocation.Activity624_2
import com.awesomeapp.todolocation.Activity624_3
import com.awesomeapp.todolocation.Fragment624_4
import com.awesomeapp.todolocation.Repository624_5
import com.awesomeapp.profilelocation.Api596_6
import com.awesomeapp.todolocation.Api624_6

@Module
@InstallIn(SingletonComponent::class)
object Module_624 {
    @Provides
    @Singleton
    fun provideRepository624_5(
        api0: Api596_6 = Api596_6()
    ): Repository624_5 {
        return Repository624_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi624_6(): Api624_6 {
        return Api624_6()
    }
}