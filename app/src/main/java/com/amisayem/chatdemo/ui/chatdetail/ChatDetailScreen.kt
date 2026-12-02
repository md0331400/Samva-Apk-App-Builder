package com.amisayem.chatdemo.ui.chatdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amisayem.chatdemo.data.DemoData
import com.amisayem.chatdemo.model.ChatMessage
import com.amisayem.chatdemo.model.MessageStatus
import com.amisayem.chatdemo.ui.components.Avatar
import com.amisayem.chatdemo.ui.components.DateChip
import com.amisayem.chatdemo.ui.components.MessageBubble
import com.amisayem.chatdemo.ui.components.TypingBubble
import com.amisayem.chatdemo.ui.theme.ChatColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatDetailViewModel(private val chatId: String) : ViewModel() {
    private val _messages = MutableStateFlow(DemoData.messagesFor(chatId))
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    private val _typing = MutableStateFlow(false)
    val typing: StateFlow<Boolean> = _typing.asStateFlow()

    val chat = DemoData.chats.first { it.id == chatId }
    private var replyIndex = 0

    fun send(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        val time = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
        val mine = ChatMessage(
            id = "m${System.currentTimeMillis()}",
            chatId = chatId,
            text = trimmed,
            time = time,
            isMine = true,
            status = MessageStatus.SENT
        )
        _messages.value = _messages.value + mine
        viewModelScope.launch {
            delay(900)
            _typing.value = true
            delay(1400)
            _typing.value = false
            val replyText = DemoData.cannedReplies[replyIndex % DemoData.cannedReplies.size]
            replyIndex++
            val reply = ChatMessage(
                id = "r${System.currentTimeMillis()}",
                chatId = chatId,
                text = replyText,
                time = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date()),
                isMine = false
            )
            _messages.value = _messages.value + reply
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatDetailScreen(
    viewModel: ChatDetailViewModel,
    onBack: () -> Unit,
    isDark: Boolean
) {
    val messages by viewModel.messages.collectAsState()
    val typing by viewModel.typing.collectAsState()
    val chat = viewModel.chat
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    // Build a flat list with date headers first, so LazyColumn order is stable.
    val rows = remember(messages) {
        val out = mutableListOf<Any>()
        var lastDate = ""
        for (m in messages) {
            if (m.dateLabel != lastDate) {
                lastDate = m.dateLabel
                out.add("date:$lastDate")
            }
            out.add(m)
        }
        out
    }
    // Rows = messages + date headers. LazyColumn has 1 spacer item before
    // the rows, so the last row sits at index rows.size.
    LaunchedEffect(rows.size, typing) {
        if (rows.isNotEmpty()) listState.animateScrollToItem(rows.size)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Avatar(contact = chat.contact, sizeDp = 36)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(chat.contact.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                            Text(
                                text = if (typing) "typing..." else chat.contact.lastSeen,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {}) { Icon(Icons.Filled.Videocam, contentDescription = "Video call") }
                    IconButton(onClick = {}) { Icon(Icons.Filled.Call, contentDescription = "Call") }
                }
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = { Text("Message") },
                    singleLine = false,
                    maxLines = 4,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(onClick = {}) {
                    Icon(Icons.Filled.AttachFile, contentDescription = "Attach")
                }
                if (input.isBlank()) {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Mic, contentDescription = "Voice")
                    }
                } else {
                    IconButton(
                        onClick = {
                            viewModel.send(input)
                            input = ""
                        },
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Filled.Send, contentDescription = "Send", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(if (isDark) ChatColors.chatBackgroundDark else ChatColors.chatBackgroundLight)
                .padding(padding)
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }
            items(rows, key = { row -> if (row is ChatMessage) row.id else row.toString() }) { row ->
                if (row is String) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        DateChip(label = row.removePrefix("date:"))
                    }
                } else if (row is ChatMessage) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = if (row.isMine) Alignment.CenterEnd else Alignment.CenterStart
                    ) {
                        MessageBubble(message = row, isDark = isDark)
                    }
                }
            }
            if (typing) {
                item {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        TypingBubble()
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}
