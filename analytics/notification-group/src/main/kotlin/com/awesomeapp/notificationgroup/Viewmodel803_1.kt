package com.awesomeapp.notificationgroup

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
import com.awesomeapp.profilegroup.Repository792_5
import com.awesomeapp.newsshare.Repository776_5
import com.awesomeapp.sharegroup.Repository800_5
import com.awesomeapp.searchgroup.Repository796_5
import com.awesomeapp.photoshare.Repository780_5
import com.awesomeapp.identitygroup.Repository788_5
import com.awesomeapp.playlistshare.Repository784_5


@HiltViewModel
class Viewmodel803_1 @Inject constructor(
    private val repository0: Repository792_5,
    private val repository1: Repository776_5,
    private val repository2: Repository800_5,
    private val repository3: Repository796_5,
    private val repository4: Repository780_5,
    private val repository5: Repository788_5,
    private val repository6: Repository784_5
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
                            { repository5.getData() },
                            { repository6.getData() }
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