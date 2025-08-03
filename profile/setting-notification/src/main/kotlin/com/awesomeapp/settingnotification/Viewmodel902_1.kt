package com.awesomeapp.settingnotification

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
import com.awesomeapp.podcastmessage.Repository876_5
import com.awesomeapp.messagenotification.Repository900_5
import com.awesomeapp.cartnotification.Repository888_5
import com.awesomeapp.networknotification.Repository896_5
import com.awesomeapp.contactnotification.Repository884_5
import com.awesomeapp.mediamessage.Repository880_5
import com.awesomeapp.commentnotification.Repository892_5


@HiltViewModel
class Viewmodel902_1 @Inject constructor(
    private val repository0: Repository876_5,
    private val repository1: Repository900_5,
    private val repository2: Repository888_5,
    private val repository3: Repository896_5,
    private val repository4: Repository884_5,
    private val repository5: Repository880_5,
    private val repository6: Repository892_5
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