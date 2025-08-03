package com.awesomeapp.identitygroup

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.calendarshare.Api764_6
import com.awesomeapp.fileshare.Api768_6
import com.awesomeapp.accountshare.Api756_6
import com.awesomeapp.groupshare.Api752_6


@Singleton
class Repository788_5 @Inject constructor(
    private val api0: Api764_6,
    private val api1: Api768_6,
    private val api2: Api756_6,
    private val api3: Api752_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}