package com.awesomeapp.loginnetwork

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.settinglocation.Api608_6
import com.awesomeapp.reportlocation.Api612_6
import com.awesomeapp.todolocation.Api624_6


@Singleton
class Repository640_5 @Inject constructor(
    private val api0: Api608_6,
    private val api1: Api612_6,
    private val api2: Api624_6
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