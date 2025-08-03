package com.awesomeapp.calendarshare

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.pushshare.Api736_6
import com.awesomeapp.checkoutshare.Api740_6
import com.awesomeapp.articlesync.Api728_6
import com.awesomeapp.locationshare.Api748_6


@Singleton
class Repository764_5 @Inject constructor(
    private val api0: Api736_6,
    private val api1: Api740_6,
    private val api2: Api728_6,
    private val api3: Api748_6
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