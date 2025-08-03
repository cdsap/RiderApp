package com.awesomeapp.checkoutshare.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.checkoutshare.Viewmodel740_1
import com.awesomeapp.checkoutshare.Activity740_2
import com.awesomeapp.checkoutshare.Activity740_3
import com.awesomeapp.checkoutshare.Fragment740_4
import com.awesomeapp.checkoutshare.Repository740_5
import com.awesomeapp.mapsync.Api724_6
import com.awesomeapp.checkoutshare.Api740_6

@Module
@InstallIn(SingletonComponent::class)
object Module_740 {
    @Provides
    @Singleton
    fun provideRepository740_5(
        api0: Api724_6 = Api724_6()
    ): Repository740_5 {
        return Repository740_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi740_6(): Api740_6 {
        return Api740_6()
    }
}