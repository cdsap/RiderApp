package com.awesomeapp.mapnotification

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.networknotification.Api896_6
import com.awesomeapp.podcastmessage.Api876_6
import com.awesomeapp.mediamessage.Api880_6


@Singleton
class Repository920_5 @Inject constructor(
    private val api0: Api896_6,
    private val api1: Api876_6,
    private val api2: Api880_6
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