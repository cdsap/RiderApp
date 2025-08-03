package com.awesomeapp.usermessage

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.reportgroup.Api808_6
import com.awesomeapp.timergroup.Api816_6
import com.awesomeapp.forecastgroup.Api824_6


@Singleton
class Repository840_5 @Inject constructor(
    private val api0: Api808_6,
    private val api1: Api816_6,
    private val api2: Api824_6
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