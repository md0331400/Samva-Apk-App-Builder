package com.amisayem.chatdemo.model

enum class MessageStatus { SENT, DELIVERED, READ }

data class Contact(
    val id: String,
    val name: String,
    val initials: String,
    // ARGB colour for the solid avatar, e.g. 0xFF2F6B5A
    val avatarColor: Long,
    val isOnline: Boolean = false,
    val lastSeen: String = ""
)

data class Chat(
    val id: String,
    val contact: Contact,
    val lastMessage: String,
    val time: String,
    val unreadCount: Int = 0,
    val isPinned: Boolean = false,
    val isGroup: Boolean = false
)

data class ChatMessage(
    val id: String,
    val chatId: String,
    val text: String,
    val time: String,
    val isMine: Boolean,
    val status: MessageStatus = MessageStatus.READ,
    // "Today" or "Yesterday" — used for the date divider
    val dateLabel: String = "Today"
)
