package com.awesomeapp.searchlocation.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.searchlocation.Viewmodel600_1
import com.awesomeapp.searchlocation.Activity600_2
import com.awesomeapp.searchlocation.Activity600_3
import com.awesomeapp.searchlocation.Fragment600_4
import com.awesomeapp.searchlocation.Repository600_5
import com.awesomeapp.calendarsearch.Api568_6
import com.awesomeapp.accountsearch.Api560_6
import com.awesomeapp.locationsearch.Api552_6
import com.awesomeapp.groupsearch.Api556_6
import com.awesomeapp.logsearch.Api564_6
import com.awesomeapp.searchlocation.Api600_6

@Module
@InstallIn(SingletonComponent::class)
object Module_600 {
    @Provides
    @Singleton
    fun provideRepository600_5(
        api0: Api568_6 = Api568_6(),
        api1: Api560_6 = Api560_6(),
        api2: Api552_6 = Api552_6(),
        api3: Api556_6 = Api556_6(),
        api4: Api564_6 = Api564_6()
    ): Repository600_5 {
        return Repository600_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi600_6(): Api600_6 {
        return Api600_6()
    }
}