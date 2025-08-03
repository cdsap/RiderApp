package com.awesomeapp.documentnotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.documentnotification.Viewmodel916_1
import com.awesomeapp.documentnotification.Activity916_2
import com.awesomeapp.documentnotification.Activity916_3
import com.awesomeapp.documentnotification.Fragment916_4
import com.awesomeapp.documentnotification.Repository916_5
import com.awesomeapp.commentnotification.Api892_6
import com.awesomeapp.documentnotification.Api916_6

@Module
@InstallIn(SingletonComponent::class)
object Module_916 {
    @Provides
    @Singleton
    fun provideRepository916_5(
        api0: Api892_6 = Api892_6()
    ): Repository916_5 {
        return Repository916_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi916_6(): Api916_6 {
        return Api916_6()
    }
}