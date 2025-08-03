package com.awesomeapp.sessionpost

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.notecomment.Api476_6
import com.awesomeapp.contactpost.Api492_6
import com.awesomeapp.podcastcomment.Api484_6
import com.awesomeapp.cartpost.Api496_6


@Singleton
class Repository512_5 @Inject constructor(
    private val api0: Api476_6,
    private val api1: Api492_6,
    private val api2: Api484_6,
    private val api3: Api496_6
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