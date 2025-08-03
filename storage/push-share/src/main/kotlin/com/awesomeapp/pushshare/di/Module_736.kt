package com.awesomeapp.pushshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.pushshare.Viewmodel736_1
import com.awesomeapp.pushshare.Activity736_2
import com.awesomeapp.pushshare.Activity736_3
import com.awesomeapp.pushshare.Fragment736_4
import com.awesomeapp.pushshare.Repository736_5
import com.awesomeapp.statussync.Api712_6
import com.awesomeapp.pushshare.Api736_6

@Module
@InstallIn(SingletonComponent::class)
object Module_736 {
    @Provides
    @Singleton
    fun provideRepository736_5(
        api0: Api712_6 = Api712_6()
    ): Repository736_5 {
        return Repository736_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi736_6(): Api736_6 {
        return Api736_6()
    }
}