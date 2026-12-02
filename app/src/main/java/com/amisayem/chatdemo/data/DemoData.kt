package com.amisayem.chatdemo.data

import com.amisayem.chatdemo.model.Chat
import com.amisayem.chatdemo.model.ChatMessage
import com.amisayem.chatdemo.model.Contact
import com.amisayem.chatdemo.model.MessageStatus

object DemoData {

    val contacts = listOf(
        Contact("c1", "Rafid Hasan", "RH", 0xFF2F6B5A, isOnline = true, lastSeen = "online"),
        Contact("c2", "Nusrat Jahan", "NJ", 0xFF7A4A2B, isOnline = true, lastSeen = "online"),
        Contact("c3", "Tanvir Ahmed", "TA", 0xFF3A5A7A, isOnline = false, lastSeen = "last seen 10:42 PM"),
        Contact("c4", "Sakib Rahman", "SR", 0xFF5A3A6B, isOnline = false, lastSeen = "last seen today 8:15 PM"),
        Contact("c5", "Mim Akter", "MA", 0xFF6B2F3A, isOnline = true, lastSeen = "online"),
        Contact("c6", "Arif Hossain", "AH", 0xFF2B5A4A, isOnline = false, lastSeen = "last seen yesterday"),
        Contact("c7", "Family Group", "FG", 0xFF4A4A3A, isOnline = false, lastSeen = "12 members"),
        Contact("c8", "Shakib Al Hasan", "SH", 0xFF3A3A5A, isOnline = false, lastSeen = "last seen 6:30 PM"),
        Contact("c9", "Lamiya Sultana", "LS", 0xFF6B5A2B, isOnline = true, lastSeen = "online"),
        Contact("c10", "Rifat Chowdhury", "RC", 0xFF2F4A3A, isOnline = false, lastSeen = "last seen today 4:02 PM")
    )

    private fun contact(id: String) = contacts.first { it.id == id }

    val chats = listOf(
        Chat("c1", contact("c1"), "Kal class e asba to?", "11:48 PM", unreadCount = 2, isPinned = true),
        Chat("c2", contact("c2"), "Photo gulo pathaisi, check koro", "11:32 PM", unreadCount = 1),
        Chat("c3", contact("c3"), "Ok, done. Ami kal bolbo.", "10:42 PM"),
        Chat("c4", contact("c4"), "Match ta ajke dekhso?", "9:15 PM", unreadCount = 3),
        Chat("c5", contact("c5"), "Thank you so much", "8:40 PM"),
        Chat("c6", contact("c6"), "File ta drive e upload disi", "7:05 PM"),
        Chat("c7", contact("c7"), "Rafid: Eid e sobai asba?", "6:22 PM", isGroup = true),
        Chat("c8", contact("c8"), "Voice note ta sunso?", "5:48 PM"),
        Chat("c9", contact("c9"), "Assignment ta sesh?", "4:12 PM", unreadCount = 1),
        Chat("c10", contact("c10"), "Ok, bye. Kal kotha hobe.", "2:30 PM")
    )

    fun messagesFor(chatId: String): List<ChatMessage> = when (chatId) {
        "c1" -> listOf(
            ChatMessage("m1", chatId, "Assalamu Alaikum", "10:12 PM", isMine = false, dateLabel = "Yesterday"),
            ChatMessage("m2", chatId, "Walaikum Salam, kemon aso?", "10:14 PM", isMine = true, dateLabel = "Yesterday"),
            ChatMessage("m3", chatId, "Alhamdulillah valo. Kal class e asba to?", "11:30 PM", isMine = false, dateLabel = "Today"),
            ChatMessage("m4", chatId, "Ha, asbo. 9 tar age asbo.", "11:35 PM", isMine = true, status = MessageStatus.READ, dateLabel = "Today"),
            ChatMessage("m5", chatId, "Thik ache, dekha hobe.", "11:48 PM", isMine = false, dateLabel = "Today")
        )
        "c2" -> listOf(
            ChatMessage("m1", chatId, "Photo gulo pathaisi, check koro", "11:32 PM", isMine = false),
            ChatMessage("m2", chatId, "Dekhsi, onek sundor hoise", "11:33 PM", isMine = true, status = MessageStatus.DELIVERED)
        )
        else -> listOf(
            ChatMessage("m1", chatId, "Hi, kemon aso?", "8:00 PM", isMine = false, dateLabel = "Yesterday"),
            ChatMessage("m2", chatId, "Valo asi, tumi?", "8:02 PM", isMine = true, status = MessageStatus.READ, dateLabel = "Yesterday"),
            ChatMessage("m3", chatId, chats.first { it.id == chatId }.lastMessage, "9:00 PM", isMine = false, dateLabel = "Today")
        )
    }

    val cannedReplies = listOf(
        "Thik ache, bujhsi.",
        "Ha, ami kal janabo.",
        "Ok, dekha hobe.",
        "Valo, tumi bolo.",
        "Eita thik ache."
    )
}
