package com.awesomeapp.locationshare

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.statussync.Api712_6
import com.awesomeapp.eventsync.Api716_6
import com.awesomeapp.sessionsync.Api708_6


@Singleton
class Repository748_5 @Inject constructor(
    private val api0: Api712_6,
    private val api1: Api716_6,
    private val api2: Api708_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}