package com.kishibashi.androidapp.sample.chat.compose.ui.chat.roomlist

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class ChatRoomListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ChatRoomListScreenUiState())
    val uiState: StateFlow<ChatRoomListScreenUiState> = _uiState.asStateFlow()
}
