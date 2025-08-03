package com.awesomeapp.gallerysync.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.gallerysync.Viewmodel732_1
import com.awesomeapp.gallerysync.Activity732_2
import com.awesomeapp.gallerysync.Activity732_3
import com.awesomeapp.gallerysync.Fragment732_4
import com.awesomeapp.gallerysync.Repository732_5
import com.awesomeapp.statussync.Api712_6
import com.awesomeapp.messagesync.Api704_6
import com.awesomeapp.gallerysync.Api732_6

@Module
@InstallIn(SingletonComponent::class)
object Module_732 {
    @Provides
    @Singleton
    fun provideRepository732_5(
        api0: Api712_6 = Api712_6(),
        api1: Api704_6 = Api704_6()
    ): Repository732_5 {
        return Repository732_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi732_6(): Api732_6 {
        return Api732_6()
    }
}