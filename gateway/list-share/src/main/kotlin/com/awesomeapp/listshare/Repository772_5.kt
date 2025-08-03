package com.awesomeapp.listshare

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.checkoutshare.Api740_6
import com.awesomeapp.pushshare.Api736_6
import com.awesomeapp.locationshare.Api748_6
import com.awesomeapp.feedshare.Api744_6
import com.awesomeapp.gallerysync.Api732_6
import com.awesomeapp.articlesync.Api728_6


@Singleton
class Repository772_5 @Inject constructor(
    private val api0: Api740_6,
    private val api1: Api736_6,
    private val api2: Api748_6,
    private val api3: Api744_6,
    private val api4: Api732_6,
    private val api5: Api728_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() },
                        { api4.fetchData() },
                        { api5.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}