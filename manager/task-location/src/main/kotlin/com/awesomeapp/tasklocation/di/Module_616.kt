package com.awesomeapp.tasklocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.tasklocation.Viewmodel616_1
import com.awesomeapp.tasklocation.Activity616_2
import com.awesomeapp.tasklocation.Activity616_3
import com.awesomeapp.tasklocation.Fragment616_4
import com.awesomeapp.tasklocation.Repository616_5
import com.awesomeapp.profilelocation.Api596_6
import com.awesomeapp.identitylocation.Api592_6
import com.awesomeapp.tasklocation.Api616_6

@Module
@InstallIn(SingletonComponent::class)
object Module_616 {
    @Provides
    @Singleton
    fun provideRepository616_5(
        api0: Api596_6 = Api596_6(),
        api1: Api592_6 = Api592_6()
    ): Repository616_5 {
        return Repository616_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi616_6(): Api616_6 {
        return Api616_6()
    }
}