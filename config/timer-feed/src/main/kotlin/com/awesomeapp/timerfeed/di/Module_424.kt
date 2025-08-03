package com.awesomeapp.timerfeed.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.timerfeed.Viewmodel424_1
import com.awesomeapp.timerfeed.Activity424_2
import com.awesomeapp.timerfeed.Activity424_3
import com.awesomeapp.timerfeed.Fragment424_4
import com.awesomeapp.timerfeed.Repository424_5
import com.awesomeapp.identityfeed.Api396_6
import com.awesomeapp.timerfeed.Api424_6

@Module
@InstallIn(SingletonComponent::class)
object Module_424 {
    @Provides
    @Singleton
    fun provideRepository424_5(
        api0: Api396_6 = Api396_6()
    ): Repository424_5 {
        return Repository424_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi424_6(): Api424_6 {
        return Api424_6()
    }
}