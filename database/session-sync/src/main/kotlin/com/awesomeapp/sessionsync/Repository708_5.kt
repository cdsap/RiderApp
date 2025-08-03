package com.awesomeapp.sessionsync

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.weathernetwork.Api676_6
import com.awesomeapp.networksync.Api700_6
import com.awesomeapp.podcastnetwork.Api680_6
import com.awesomeapp.medianetwork.Api684_6
import com.awesomeapp.commentsync.Api696_6
import com.awesomeapp.cartsync.Api692_6
import com.awesomeapp.contactsync.Api688_6


@Singleton
class Repository708_5 @Inject constructor(
    private val api0: Api676_6,
    private val api1: Api700_6,
    private val api2: Api680_6,
    private val api3: Api684_6,
    private val api4: Api696_6,
    private val api5: Api692_6,
    private val api6: Api688_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() },
                        { api4.fetchData() },
                        { api5.fetchData() },
                        { api6.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}