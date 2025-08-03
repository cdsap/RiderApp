package com.awesomeapp.settinglocation

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.listsearch.Api576_6
import com.awesomeapp.profilelocation.Api596_6
import com.awesomeapp.searchlocation.Api600_6
import com.awesomeapp.playlistsearch.Api588_6
import com.awesomeapp.identitylocation.Api592_6


@Singleton
class Repository608_5 @Inject constructor(
    private val api0: Api576_6,
    private val api1: Api596_6,
    private val api2: Api600_6,
    private val api3: Api588_6,
    private val api4: Api592_6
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