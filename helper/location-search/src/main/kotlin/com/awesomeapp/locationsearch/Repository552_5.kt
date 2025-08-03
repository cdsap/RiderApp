package com.awesomeapp.locationsearch

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.checkoutsearch.Api544_6
import com.awesomeapp.gallerypost.Api536_6
import com.awesomeapp.feedsearch.Api548_6
import com.awesomeapp.pushsearch.Api540_6


@Singleton
class Repository552_5 @Inject constructor(
    private val api0: Api544_6,
    private val api1: Api536_6,
    private val api2: Api548_6,
    private val api3: Api540_6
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