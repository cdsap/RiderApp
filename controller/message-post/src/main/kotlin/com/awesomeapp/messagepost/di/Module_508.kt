package com.awesomeapp.messagepost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.messagepost.Viewmodel508_1
import com.awesomeapp.messagepost.Activity508_2
import com.awesomeapp.messagepost.Activity508_3
import com.awesomeapp.messagepost.Fragment508_4
import com.awesomeapp.messagepost.Repository508_5
import com.awesomeapp.contactpost.Api492_6
import com.awesomeapp.messagepost.Api508_6

@Module
@InstallIn(SingletonComponent::class)
object Module_508 {
    @Provides
    @Singleton
    fun provideRepository508_5(
        api0: Api492_6 = Api492_6()
    ): Repository508_5 {
        return Repository508_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi508_6(): Api508_6 {
        return Api508_6()
    }
}