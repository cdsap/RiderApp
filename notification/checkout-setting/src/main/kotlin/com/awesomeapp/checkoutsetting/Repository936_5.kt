package com.awesomeapp.checkoutsetting

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.articlenotification.Api924_6
import com.awesomeapp.mapnotification.Api920_6
import com.awesomeapp.sessionnotification.Api904_6


@Singleton
class Repository936_5 @Inject constructor(
    private val api0: Api924_6,
    private val api1: Api920_6,
    private val api2: Api904_6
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