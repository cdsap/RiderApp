package com.awesomeapp.playlistgroup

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
import com.awesomeapp.timergroup.Repository816_5
import com.awesomeapp.settinggroup.Repository804_5
import com.awesomeapp.forecastgroup.Repository824_5
import com.awesomeapp.reportgroup.Repository808_5
import com.awesomeapp.todogroup.Repository820_5
import com.awesomeapp.taskgroup.Repository812_5


@HiltViewModel
class Viewmodel833_1 @Inject constructor(
    private val repository0: Repository816_5,
    private val repository1: Repository804_5,
    private val repository2: Repository824_5,
    private val repository3: Repository808_5,
    private val repository4: Repository820_5,
    private val repository5: Repository812_5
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