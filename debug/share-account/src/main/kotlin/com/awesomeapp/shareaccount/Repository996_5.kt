package com.awesomeapp.shareaccount

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.accountsetting.Api952_6
import com.awesomeapp.calendarsetting.Api960_6


@Singleton
class Repository996_5 @Inject constructor(
    private val api0: Api956_6,
    private val api1: Api952_6,
    private val api2: Api960_6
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