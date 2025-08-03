package com.awesomeapp.loginmessage

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.taskgroup.Api812_6
import com.awesomeapp.forecastgroup.Api824_6
import com.awesomeapp.settinggroup.Api804_6
import com.awesomeapp.reportgroup.Api808_6


@Singleton
class Repository836_5 @Inject constructor(
    private val api0: Api812_6,
    private val api1: Api824_6,
    private val api2: Api804_6,
    private val api3: Api808_6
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