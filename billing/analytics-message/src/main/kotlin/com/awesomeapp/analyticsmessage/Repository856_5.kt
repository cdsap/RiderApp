package com.awesomeapp.analyticsmessage

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.videogroup.Api828_6
import com.awesomeapp.syncmessage.Api848_6
import com.awesomeapp.postmessage.Api844_6
import com.awesomeapp.loginmessage.Api836_6
import com.awesomeapp.usermessage.Api840_6


@Singleton
class Repository856_5 @Inject constructor(
    private val api0: Api828_6,
    private val api1: Api848_6,
    private val api2: Api844_6,
    private val api3: Api836_6,
    private val api4: Api840_6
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