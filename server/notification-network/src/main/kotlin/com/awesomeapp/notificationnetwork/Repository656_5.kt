package com.awesomeapp.notificationnetwork

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.forecastlocation.Api628_6
import com.awesomeapp.videolocation.Api632_6
import com.awesomeapp.usernetwork.Api644_6
import com.awesomeapp.postnetwork.Api648_6
import com.awesomeapp.loginnetwork.Api640_6


@Singleton
class Repository656_5 @Inject constructor(
    private val api0: Api628_6,
    private val api1: Api632_6,
    private val api2: Api644_6,
    private val api3: Api648_6,
    private val api4: Api640_6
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