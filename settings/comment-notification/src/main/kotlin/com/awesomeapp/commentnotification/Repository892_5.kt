package com.awesomeapp.commentnotification

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.weathermessage.Api872_6
import com.awesomeapp.notificationmessage.Api852_6
import com.awesomeapp.metricmessage.Api860_6
import com.awesomeapp.analyticsmessage.Api856_6
import com.awesomeapp.notemessage.Api868_6
import com.awesomeapp.alarmmessage.Api864_6


@Singleton
class Repository892_5 @Inject constructor(
    private val api0: Api872_6,
    private val api1: Api852_6,
    private val api2: Api860_6,
    private val api3: Api856_6,
    private val api4: Api868_6,
    private val api5: Api864_6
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