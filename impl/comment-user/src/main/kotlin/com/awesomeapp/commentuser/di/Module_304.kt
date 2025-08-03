package com.awesomeapp.commentuser.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.commentuser.Viewmodel304_1
import com.awesomeapp.commentuser.Activity304_2
import com.awesomeapp.commentuser.Activity304_3
import com.awesomeapp.commentuser.Fragment304_4
import com.awesomeapp.commentuser.Repository304_5
import com.awesomeapp.alarmcart.Api276_6
import com.awesomeapp.mediacart.Api292_6
import com.awesomeapp.podcastcart.Api288_6
import com.awesomeapp.weathercart.Api284_6
import com.awesomeapp.notecart.Api280_6
import com.awesomeapp.contactuser.Api296_6
import com.awesomeapp.cartuser.Api300_6
import com.awesomeapp.commentuser.Api304_6

@Module
@InstallIn(SingletonComponent::class)
object Module_304 {
    @Provides
    @Singleton
    fun provideRepository304_5(
        api0: Api276_6 = Api276_6(),
        api1: Api292_6 = Api292_6(),
        api2: Api288_6 = Api288_6(),
        api3: Api284_6 = Api284_6(),
        api4: Api280_6 = Api280_6(),
        api5: Api296_6 = Api296_6(),
        api6: Api300_6 = Api300_6()
    ): Repository304_5 {
        return Repository304_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi304_6(): Api304_6 {
        return Api304_6()
    }
}