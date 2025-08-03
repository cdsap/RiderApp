package com.awesomeapp.commentuser

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.alarmcart.Api276_6
import com.awesomeapp.mediacart.Api292_6
import com.awesomeapp.podcastcart.Api288_6
import com.awesomeapp.weathercart.Api284_6
import com.awesomeapp.notecart.Api280_6
import com.awesomeapp.contactuser.Api296_6
import com.awesomeapp.cartuser.Api300_6


@Singleton
class Repository304_5 @Inject constructor(
    private val api0: Api276_6,
    private val api1: Api292_6,
    private val api2: Api288_6,
    private val api3: Api284_6,
    private val api4: Api280_6,
    private val api5: Api296_6,
    private val api6: Api300_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() },
                        { api4.fetchData() },
                        { api5.fetchData() },
                        { api6.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}