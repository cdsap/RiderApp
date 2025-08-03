package com.awesomeapp.videogroup.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.videogroup.Viewmodel828_1
import com.awesomeapp.videogroup.Activity828_2
import com.awesomeapp.videogroup.Activity828_3
import com.awesomeapp.videogroup.Fragment828_4
import com.awesomeapp.videogroup.Repository828_5
import com.awesomeapp.taskgroup.Api812_6
import com.awesomeapp.forecastgroup.Api824_6
import com.awesomeapp.videogroup.Api828_6

@Module
@InstallIn(SingletonComponent::class)
object Module_828 {
    @Provides
    @Singleton
    fun provideRepository828_5(
        api0: Api812_6 = Api812_6(),
        api1: Api824_6 = Api824_6()
    ): Repository828_5 {
        return Repository828_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi828_6(): Api828_6 {
        return Api828_6()
    }
}