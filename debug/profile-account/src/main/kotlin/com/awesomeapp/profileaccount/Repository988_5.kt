package com.awesomeapp.profileaccount

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.filesetting.Api964_6
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.listsetting.Api968_6


@Singleton
class Repository988_5 @Inject constructor(
    private val api0: Api964_6,
    private val api1: Api956_6,
    private val api2: Api968_6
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