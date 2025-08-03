package com.awesomeapp.weathernetwork

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject
import com.awesomeapp.syncnetwork.Repository652_5
import com.awesomeapp.analyticsnetwork.Repository660_5
import com.awesomeapp.alarmnetwork.Repository668_5
import com.awesomeapp.metricnetwork.Repository664_5
import com.awesomeapp.notenetwork.Repository672_5
import com.awesomeapp.notificationnetwork.Repository656_5


@HiltViewModel
class Viewmodel676_1 @Inject constructor(
    private val repository0: Repository652_5,
    private val repository1: Repository660_5,
    private val repository2: Repository668_5,
    private val repository3: Repository664_5,
    private val repository4: Repository672_5,
    private val repository5: Repository656_5
) : ViewModel() {
    private val _state = MutableStateFlow<String>("")
    val state: StateFlow<String> = _state.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val data = coroutineScope {
                    val fetchers = listOf<suspend () -> String>(
                        { repository0.getData() },
                            { repository1.getData() },
                            { repository2.getData() },
                            { repository3.getData() },
                            { repository4.getData() },
                            { repository5.getData() }
                    )
                    val results = fetchers.map { fetcher ->
                        async { fetcher() }
                    }.awaitAll()
                    results.joinToString("")
                }
                _state.emit(data)
            } catch (e: Exception) {
                _state.emit("Error: ${e.message}")
            }
        }
    }
}