package com.awesomeapp.searchlocation

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.calendarsearch.Api568_6
import com.awesomeapp.accountsearch.Api560_6
import com.awesomeapp.locationsearch.Api552_6
import com.awesomeapp.groupsearch.Api556_6
import com.awesomeapp.logsearch.Api564_6


@Singleton
class Repository600_5 @Inject constructor(
    private val api0: Api568_6,
    private val api1: Api560_6,
    private val api2: Api552_6,
    private val api3: Api556_6,
    private val api4: Api564_6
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