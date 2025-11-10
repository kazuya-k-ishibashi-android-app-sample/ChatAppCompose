package com.kishibashi.androidapp.sample.chat.compose.ui.chat.roomlist

import com.kishibashi.androidapp.sample.chat.compose.data.chat.ChatRoom

data class ChatRoomListScreenUiState(
    val chatRoomList: List<ChatRoom> = emptyList()
)
