package com.awesomeapp.searchfeed.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.searchfeed.Viewmodel404_1
import com.awesomeapp.searchfeed.Activity404_2
import com.awesomeapp.searchfeed.Activity404_3
import com.awesomeapp.searchfeed.Fragment404_4
import com.awesomeapp.searchfeed.Repository404_5
import com.awesomeapp.fileprofile.Api376_6
import com.awesomeapp.listprofile.Api380_6
import com.awesomeapp.photoprofile.Api388_6
import com.awesomeapp.identityfeed.Api396_6
import com.awesomeapp.playlistprofile.Api392_6
import com.awesomeapp.newsprofile.Api384_6
import com.awesomeapp.profilefeed.Api400_6
import com.awesomeapp.searchfeed.Api404_6

@Module
@InstallIn(SingletonComponent::class)
object Module_404 {
    @Provides
    @Singleton
    fun provideRepository404_5(
        api0: Api376_6 = Api376_6(),
        api1: Api380_6 = Api380_6(),
        api2: Api388_6 = Api388_6(),
        api3: Api396_6 = Api396_6(),
        api4: Api392_6 = Api392_6(),
        api5: Api384_6 = Api384_6(),
        api6: Api400_6 = Api400_6()
    ): Repository404_5 {
        return Repository404_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi404_6(): Api404_6 {
        return Api404_6()
    }
}