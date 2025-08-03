package com.awesomeapp.reportgroup

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.identitygroup.Api788_6
import com.awesomeapp.searchgroup.Api796_6
import com.awesomeapp.sharegroup.Api800_6


@Singleton
class Repository808_5 @Inject constructor(
    private val api0: Api788_6,
    private val api1: Api796_6,
    private val api2: Api800_6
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