package com.awesomeapp.photosetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.photosetting.Viewmodel976_1
import com.awesomeapp.photosetting.Activity976_2
import com.awesomeapp.photosetting.Activity976_3
import com.awesomeapp.photosetting.Fragment976_4
import com.awesomeapp.photosetting.Repository976_5
import com.awesomeapp.newssetting.Api972_6
import com.awesomeapp.photosetting.Api976_6

@Module
@InstallIn(SingletonComponent::class)
object Module_976 {
    @Provides
    @Singleton
    fun provideRepository976_5(
        api0: Api972_6 = Api972_6()
    ): Repository976_5 {
        return Repository976_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi976_6(): Api976_6 {
        return Api976_6()
    }
}