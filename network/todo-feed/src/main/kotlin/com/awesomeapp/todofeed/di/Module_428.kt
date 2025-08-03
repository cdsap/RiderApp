package com.awesomeapp.todofeed.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.todofeed.Viewmodel428_1
import com.awesomeapp.todofeed.Activity428_2
import com.awesomeapp.todofeed.Activity428_3
import com.awesomeapp.todofeed.Fragment428_4
import com.awesomeapp.todofeed.Repository428_5
import com.awesomeapp.searchfeed.Api404_6
import com.awesomeapp.reportfeed.Api416_6
import com.awesomeapp.settingfeed.Api412_6
import com.awesomeapp.timerfeed.Api424_6
import com.awesomeapp.sharefeed.Api408_6
import com.awesomeapp.todofeed.Api428_6

@Module
@InstallIn(SingletonComponent::class)
object Module_428 {
    @Provides
    @Singleton
    fun provideRepository428_5(
        api0: Api404_6 = Api404_6(),
        api1: Api416_6 = Api416_6(),
        api2: Api412_6 = Api412_6(),
        api3: Api424_6 = Api424_6(),
        api4: Api408_6 = Api408_6()
    ): Repository428_5 {
        return Repository428_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi428_6(): Api428_6 {
        return Api428_6()
    }
}