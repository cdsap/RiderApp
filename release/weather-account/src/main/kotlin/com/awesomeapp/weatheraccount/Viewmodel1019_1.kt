package com.awesomeapp.weatheraccount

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
import com.awesomeapp.searchaccount.Repository992_5
import com.awesomeapp.shareaccount.Repository996_5
import com.awesomeapp.profileaccount.Repository988_5
import com.awesomeapp.identityaccount.Repository984_5
import com.awesomeapp.settingaccount.Repository1000_5
import com.awesomeapp.photosetting.Repository976_5
import com.awesomeapp.playlistsetting.Repository980_5


@HiltViewModel
class Viewmodel1019_1 @Inject constructor(
    private val repository0: Repository992_5,
    private val repository1: Repository996_5,
    private val repository2: Repository988_5,
    private val repository3: Repository984_5,
    private val repository4: Repository1000_5,
    private val repository5: Repository976_5,
    private val repository6: Repository980_5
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