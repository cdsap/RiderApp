package com.awesomeapp.calendarsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.calendarsearch.Viewmodel568_1
import com.awesomeapp.calendarsearch.Activity568_2
import com.awesomeapp.calendarsearch.Activity568_3
import com.awesomeapp.calendarsearch.Fragment568_4
import com.awesomeapp.calendarsearch.Repository568_5
import com.awesomeapp.articlepost.Api532_6
import com.awesomeapp.calendarsearch.Api568_6

@Module
@InstallIn(SingletonComponent::class)
object Module_568 {
    @Provides
    @Singleton
    fun provideRepository568_5(
        api0: Api532_6 = Api532_6()
    ): Repository568_5 {
        return Repository568_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi568_6(): Api568_6 {
        return Api568_6()
    }
}