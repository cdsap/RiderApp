package com.awesomeapp.listsearch.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listsearch.Viewmodel576_1
import com.awesomeapp.listsearch.Activity576_2
import com.awesomeapp.listsearch.Activity576_3
import com.awesomeapp.listsearch.Fragment576_4
import com.awesomeapp.listsearch.Repository576_5
import com.awesomeapp.filesearch.Api572_6
import com.awesomeapp.groupsearch.Api556_6
import com.awesomeapp.logsearch.Api564_6
import com.awesomeapp.calendarsearch.Api568_6
import com.awesomeapp.accountsearch.Api560_6
import com.awesomeapp.listsearch.Api576_6

@Module
@InstallIn(SingletonComponent::class)
object Module_576 {
    @Provides
    @Singleton
    fun provideRepository576_5(
        api0: Api572_6 = Api572_6(),
        api1: Api556_6 = Api556_6(),
        api2: Api564_6 = Api564_6(),
        api3: Api568_6 = Api568_6(),
        api4: Api560_6 = Api560_6()
    ): Repository576_5 {
        return Repository576_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi576_6(): Api576_6 {
        return Api576_6()
    }
}