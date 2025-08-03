package com.awesomeapp.usercomment.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.usercomment.Viewmodel448_1
import com.awesomeapp.usercomment.Activity448_2
import com.awesomeapp.usercomment.Activity448_3
import com.awesomeapp.usercomment.Fragment448_4
import com.awesomeapp.usercomment.Repository448_5
import com.awesomeapp.settingfeed.Api412_6
import com.awesomeapp.searchfeed.Api404_6
import com.awesomeapp.sharefeed.Api408_6
import com.awesomeapp.reportfeed.Api416_6
import com.awesomeapp.taskfeed.Api420_6
import com.awesomeapp.usercomment.Api448_6

@Module
@InstallIn(SingletonComponent::class)
object Module_448 {
    @Provides
    @Singleton
    fun provideRepository448_5(
        api0: Api412_6 = Api412_6(),
        api1: Api404_6 = Api404_6(),
        api2: Api408_6 = Api408_6(),
        api3: Api416_6 = Api416_6(),
        api4: Api420_6 = Api420_6()
    ): Repository448_5 {
        return Repository448_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi448_6(): Api448_6 {
        return Api448_6()
    }
}