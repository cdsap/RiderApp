package com.awesomeapp.listsetting.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listsetting.Viewmodel968_1
import com.awesomeapp.listsetting.Activity968_2
import com.awesomeapp.listsetting.Activity968_3
import com.awesomeapp.listsetting.Fragment968_4
import com.awesomeapp.listsetting.Repository968_5
import com.awesomeapp.locationsetting.Api944_6
import com.awesomeapp.checkoutsetting.Api936_6
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.feedsetting.Api940_6
import com.awesomeapp.gallerynotification.Api928_6
import com.awesomeapp.listsetting.Api968_6

@Module
@InstallIn(SingletonComponent::class)
object Module_968 {
    @Provides
    @Singleton
    fun provideRepository968_5(
        api0: Api944_6 = Api944_6(),
        api1: Api936_6 = Api936_6(),
        api2: Api948_6 = Api948_6(),
        api3: Api940_6 = Api940_6(),
        api4: Api928_6 = Api928_6()
    ): Repository968_5 {
        return Repository968_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi968_6(): Api968_6 {
        return Api968_6()
    }
}