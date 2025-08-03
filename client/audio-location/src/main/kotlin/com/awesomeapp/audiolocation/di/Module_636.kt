package com.awesomeapp.audiolocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.audiolocation.Viewmodel636_1
import com.awesomeapp.audiolocation.Activity636_2
import com.awesomeapp.audiolocation.Activity636_3
import com.awesomeapp.audiolocation.Fragment636_4
import com.awesomeapp.audiolocation.Repository636_5
import com.awesomeapp.reportlocation.Api612_6
import com.awesomeapp.sharelocation.Api604_6
import com.awesomeapp.timerlocation.Api620_6
import com.awesomeapp.tasklocation.Api616_6
import com.awesomeapp.settinglocation.Api608_6
import com.awesomeapp.audiolocation.Api636_6

@Module
@InstallIn(SingletonComponent::class)
object Module_636 {
    @Provides
    @Singleton
    fun provideRepository636_5(
        api0: Api612_6 = Api612_6(),
        api1: Api604_6 = Api604_6(),
        api2: Api620_6 = Api620_6(),
        api3: Api616_6 = Api616_6(),
        api4: Api608_6 = Api608_6()
    ): Repository636_5 {
        return Repository636_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi636_6(): Api636_6 {
        return Api636_6()
    }
}