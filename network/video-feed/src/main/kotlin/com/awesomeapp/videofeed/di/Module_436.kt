package com.awesomeapp.videofeed.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.videofeed.Viewmodel436_1
import com.awesomeapp.videofeed.Activity436_2
import com.awesomeapp.videofeed.Activity436_3
import com.awesomeapp.videofeed.Fragment436_4
import com.awesomeapp.videofeed.Repository436_5
import com.awesomeapp.sharefeed.Api408_6
import com.awesomeapp.taskfeed.Api420_6
import com.awesomeapp.timerfeed.Api424_6
import com.awesomeapp.settingfeed.Api412_6
import com.awesomeapp.searchfeed.Api404_6
import com.awesomeapp.videofeed.Api436_6

@Module
@InstallIn(SingletonComponent::class)
object Module_436 {
    @Provides
    @Singleton
    fun provideRepository436_5(
        api0: Api408_6 = Api408_6(),
        api1: Api420_6 = Api420_6(),
        api2: Api424_6 = Api424_6(),
        api3: Api412_6 = Api412_6(),
        api4: Api404_6 = Api404_6()
    ): Repository436_5 {
        return Repository436_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi436_6(): Api436_6 {
        return Api436_6()
    }
}