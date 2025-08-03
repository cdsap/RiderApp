package com.awesomeapp.audiolocation

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.reportlocation.Api612_6
import com.awesomeapp.sharelocation.Api604_6
import com.awesomeapp.timerlocation.Api620_6
import com.awesomeapp.tasklocation.Api616_6
import com.awesomeapp.settinglocation.Api608_6


@Singleton
class Repository636_5 @Inject constructor(
    private val api0: Api612_6,
    private val api1: Api604_6,
    private val api2: Api620_6,
    private val api3: Api616_6,
    private val api4: Api608_6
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