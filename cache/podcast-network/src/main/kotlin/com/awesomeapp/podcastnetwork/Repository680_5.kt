package com.awesomeapp.podcastnetwork

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.notificationnetwork.Api656_6
import com.awesomeapp.alarmnetwork.Api668_6
import com.awesomeapp.notenetwork.Api672_6
import com.awesomeapp.analyticsnetwork.Api660_6
import com.awesomeapp.metricnetwork.Api664_6
import com.awesomeapp.syncnetwork.Api652_6


@Singleton
class Repository680_5 @Inject constructor(
    private val api0: Api656_6,
    private val api1: Api668_6,
    private val api2: Api672_6,
    private val api3: Api660_6,
    private val api4: Api664_6,
    private val api5: Api652_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() },
                        { api4.fetchData() },
                        { api5.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}