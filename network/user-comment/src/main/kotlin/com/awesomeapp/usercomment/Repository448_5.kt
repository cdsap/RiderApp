package com.awesomeapp.usercomment

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.settingfeed.Api412_6
import com.awesomeapp.searchfeed.Api404_6
import com.awesomeapp.sharefeed.Api408_6
import com.awesomeapp.reportfeed.Api416_6
import com.awesomeapp.taskfeed.Api420_6


@Singleton
class Repository448_5 @Inject constructor(
    private val api0: Api412_6,
    private val api1: Api404_6,
    private val api2: Api408_6,
    private val api3: Api416_6,
    private val api4: Api420_6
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