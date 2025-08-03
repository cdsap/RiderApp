package com.awesomeapp.accountprofile.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.accountprofile.Viewmodel364_1
import com.awesomeapp.accountprofile.Activity364_2
import com.awesomeapp.accountprofile.Activity364_3
import com.awesomeapp.accountprofile.Fragment364_4
import com.awesomeapp.accountprofile.Repository364_5
import com.awesomeapp.mapuser.Api332_6
import com.awesomeapp.documentuser.Api328_6
import com.awesomeapp.checkoutprofile.Api348_6
import com.awesomeapp.galleryuser.Api340_6
import com.awesomeapp.pushprofile.Api344_6
import com.awesomeapp.articleuser.Api336_6
import com.awesomeapp.accountprofile.Api364_6

@Module
@InstallIn(SingletonComponent::class)
object Module_364 {
    @Provides
    @Singleton
    fun provideRepository364_5(
        api0: Api332_6 = Api332_6(),
        api1: Api328_6 = Api328_6(),
        api2: Api348_6 = Api348_6(),
        api3: Api340_6 = Api340_6(),
        api4: Api344_6 = Api344_6(),
        api5: Api336_6 = Api336_6()
    ): Repository364_5 {
        return Repository364_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi364_6(): Api364_6 {
        return Api364_6()
    }
}