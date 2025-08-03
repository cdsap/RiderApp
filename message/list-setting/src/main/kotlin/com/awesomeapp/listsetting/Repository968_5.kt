package com.awesomeapp.listsetting

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.locationsetting.Api944_6
import com.awesomeapp.checkoutsetting.Api936_6
import com.awesomeapp.groupsetting.Api948_6
import com.awesomeapp.feedsetting.Api940_6
import com.awesomeapp.gallerynotification.Api928_6


@Singleton
class Repository968_5 @Inject constructor(
    private val api0: Api944_6,
    private val api1: Api936_6,
    private val api2: Api948_6,
    private val api3: Api940_6,
    private val api4: Api928_6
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