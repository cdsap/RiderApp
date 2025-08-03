package com.awesomeapp.identityaccount

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.newssetting.Api972_6
import com.awesomeapp.listsetting.Api968_6
import com.awesomeapp.filesetting.Api964_6
import com.awesomeapp.logsetting.Api956_6
import com.awesomeapp.calendarsetting.Api960_6


@Singleton
class Repository984_5 @Inject constructor(
    private val api0: Api972_6,
    private val api1: Api968_6,
    private val api2: Api964_6,
    private val api3: Api956_6,
    private val api4: Api960_6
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