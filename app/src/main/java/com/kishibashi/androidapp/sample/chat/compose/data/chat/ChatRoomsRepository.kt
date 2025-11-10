package com.kishibashi.androidapp.sample.chat.compose.data.chat

import kotlinx.coroutines.flow.Flow

interface ChatRoomsRepository {
    val chatRooms: Flow<List<ChatRoom>>
    val currentChatRoom: Flow<ChatRoom?>
    val chatMessages: Flow<List<ChatMessage>>
    suspend fun addChatRoom()
    suspend fun deleteChatRoom()
}
