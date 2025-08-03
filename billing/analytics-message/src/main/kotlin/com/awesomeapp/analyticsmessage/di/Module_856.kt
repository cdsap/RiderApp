package com.awesomeapp.analyticsmessage.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.analyticsmessage.Viewmodel856_1
import com.awesomeapp.analyticsmessage.Activity856_2
import com.awesomeapp.analyticsmessage.Activity856_3
import com.awesomeapp.analyticsmessage.Fragment856_4
import com.awesomeapp.analyticsmessage.Repository856_5
import com.awesomeapp.videogroup.Api828_6
import com.awesomeapp.syncmessage.Api848_6
import com.awesomeapp.postmessage.Api844_6
import com.awesomeapp.loginmessage.Api836_6
import com.awesomeapp.usermessage.Api840_6
import com.awesomeapp.analyticsmessage.Api856_6

@Module
@InstallIn(SingletonComponent::class)
object Module_856 {
    @Provides
    @Singleton
    fun provideRepository856_5(
        api0: Api828_6 = Api828_6(),
        api1: Api848_6 = Api848_6(),
        api2: Api844_6 = Api844_6(),
        api3: Api836_6 = Api836_6(),
        api4: Api840_6 = Api840_6()
    ): Repository856_5 {
        return Repository856_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi856_6(): Api856_6 {
        return Api856_6()
    }
}