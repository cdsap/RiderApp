package com.awesomeapp.gallerynotification.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.gallerynotification.Viewmodel928_1
import com.awesomeapp.gallerynotification.Activity928_2
import com.awesomeapp.gallerynotification.Activity928_3
import com.awesomeapp.gallerynotification.Fragment928_4
import com.awesomeapp.gallerynotification.Repository928_5
import com.awesomeapp.sessionnotification.Api904_6
import com.awesomeapp.gallerynotification.Api928_6

@Module
@InstallIn(SingletonComponent::class)
object Module_928 {
    @Provides
    @Singleton
    fun provideRepository928_5(
        api0: Api904_6 = Api904_6()
    ): Repository928_5 {
        return Repository928_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi928_6(): Api928_6 {
        return Api928_6()
    }
}