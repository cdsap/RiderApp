package com.awesomeapp.metriccart.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.metriccart.Viewmodel272_1
import com.awesomeapp.metriccart.Activity272_2
import com.awesomeapp.metriccart.Activity272_3
import com.awesomeapp.metriccart.Fragment272_4
import com.awesomeapp.metriccart.Repository272_5
import com.awesomeapp.videocheckout.Api240_6
import com.awesomeapp.audiocheckout.Api244_6
import com.awesomeapp.todocheckout.Api232_6
import com.awesomeapp.metriccart.Api272_6

@Module
@InstallIn(SingletonComponent::class)
object Module_272 {
    @Provides
    @Singleton
    fun provideRepository272_5(
        api0: Api240_6 = Api240_6(),
        api1: Api244_6 = Api244_6(),
        api2: Api232_6 = Api232_6()
    ): Repository272_5 {
        return Repository272_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi272_6(): Api272_6 {
        return Api272_6()
    }
}