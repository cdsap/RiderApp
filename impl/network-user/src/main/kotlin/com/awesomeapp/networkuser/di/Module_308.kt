package com.awesomeapp.networkuser.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.networkuser.Viewmodel308_1
import com.awesomeapp.networkuser.Activity308_2
import com.awesomeapp.networkuser.Activity308_3
import com.awesomeapp.networkuser.Fragment308_4
import com.awesomeapp.networkuser.Repository308_5
import com.awesomeapp.mediacart.Api292_6
import com.awesomeapp.contactuser.Api296_6
import com.awesomeapp.networkuser.Api308_6

@Module
@InstallIn(SingletonComponent::class)
object Module_308 {
    @Provides
    @Singleton
    fun provideRepository308_5(
        api0: Api292_6 = Api292_6(),
        api1: Api296_6 = Api296_6()
    ): Repository308_5 {
        return Repository308_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi308_6(): Api308_6 {
        return Api308_6()
    }
}