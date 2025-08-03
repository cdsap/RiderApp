package com.awesomeapp.newssetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.newssetting.Viewmodel972_1
import com.awesomeapp.newssetting.Activity972_2
import com.awesomeapp.newssetting.Activity972_3
import com.awesomeapp.newssetting.Fragment972_4
import com.awesomeapp.newssetting.Repository972_5
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.gallerynotification.Api928_6
import com.awesomeapp.newssetting.Api972_6

@Module
@InstallIn(SingletonComponent::class)
object Module_972 {
    @Provides
    @Singleton
    fun provideRepository972_5(
        api0: Api948_6 = Api948_6(),
        api1: Api928_6 = Api928_6()
    ): Repository972_5 {
        return Repository972_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi972_6(): Api972_6 {
        return Api972_6()
    }
}