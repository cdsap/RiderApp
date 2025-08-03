package com.awesomeapp.commentpost.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.commentpost.Viewmodel500_1
import com.awesomeapp.commentpost.Activity500_2
import com.awesomeapp.commentpost.Activity500_3
import com.awesomeapp.commentpost.Fragment500_4
import com.awesomeapp.commentpost.Repository500_5
import com.awesomeapp.analyticscomment.Api464_6
import com.awesomeapp.alarmcomment.Api472_6
import com.awesomeapp.postcomment.Api452_6
import com.awesomeapp.metriccomment.Api468_6
import com.awesomeapp.synccomment.Api456_6
import com.awesomeapp.notificationcomment.Api460_6
import com.awesomeapp.commentpost.Api500_6

@Module
@InstallIn(SingletonComponent::class)
object Module_500 {
    @Provides
    @Singleton
    fun provideRepository500_5(
        api0: Api464_6 = Api464_6(),
        api1: Api472_6 = Api472_6(),
        api2: Api452_6 = Api452_6(),
        api3: Api468_6 = Api468_6(),
        api4: Api456_6 = Api456_6(),
        api5: Api460_6 = Api460_6()
    ): Repository500_5 {
        return Repository500_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi500_6(): Api500_6 {
        return Api500_6()
    }
}