package com.awesomeapp.messageuser.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.messageuser.Viewmodel312_1
import com.awesomeapp.messageuser.Activity312_2
import com.awesomeapp.messageuser.Activity312_3
import com.awesomeapp.messageuser.Fragment312_4
import com.awesomeapp.messageuser.Repository312_5
import com.awesomeapp.contactuser.Api296_6
import com.awesomeapp.alarmcart.Api276_6
import com.awesomeapp.podcastcart.Api288_6
import com.awesomeapp.mediacart.Api292_6
import com.awesomeapp.cartuser.Api300_6
import com.awesomeapp.messageuser.Api312_6

@Module
@InstallIn(SingletonComponent::class)
object Module_312 {
    @Provides
    @Singleton
    fun provideRepository312_5(
        api0: Api296_6 = Api296_6(),
        api1: Api276_6 = Api276_6(),
        api2: Api288_6 = Api288_6(),
        api3: Api292_6 = Api292_6(),
        api4: Api300_6 = Api300_6()
    ): Repository312_5 {
        return Repository312_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi312_6(): Api312_6 {
        return Api312_6()
    }
}