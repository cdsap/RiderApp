package com.awesomeapp.newssearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.newssearch.Viewmodel580_1
import com.awesomeapp.newssearch.Activity580_2
import com.awesomeapp.newssearch.Activity580_3
import com.awesomeapp.newssearch.Fragment580_4
import com.awesomeapp.newssearch.Repository580_5
import com.awesomeapp.calendarsearch.Api568_6
import com.awesomeapp.filesearch.Api572_6
import com.awesomeapp.logsearch.Api564_6
import com.awesomeapp.locationsearch.Api552_6
import com.awesomeapp.groupsearch.Api556_6
import com.awesomeapp.newssearch.Api580_6

@Module
@InstallIn(SingletonComponent::class)
object Module_580 {
    @Provides
    @Singleton
    fun provideRepository580_5(
        api0: Api568_6 = Api568_6(),
        api1: Api572_6 = Api572_6(),
        api2: Api564_6 = Api564_6(),
        api3: Api552_6 = Api552_6(),
        api4: Api556_6 = Api556_6()
    ): Repository580_5 {
        return Repository580_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi580_6(): Api580_6 {
        return Api580_6()
    }
}