package com.awesomeapp.cartpost

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.alarmcomment.Api472_6
import com.awesomeapp.analyticscomment.Api464_6
import com.awesomeapp.postcomment.Api452_6
import com.awesomeapp.metriccomment.Api468_6
import com.awesomeapp.synccomment.Api456_6


@Singleton
class Repository496_5 @Inject constructor(
    private val api0: Api472_6,
    private val api1: Api464_6,
    private val api2: Api452_6,
    private val api3: Api468_6,
    private val api4: Api456_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() },
                        { api4.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}