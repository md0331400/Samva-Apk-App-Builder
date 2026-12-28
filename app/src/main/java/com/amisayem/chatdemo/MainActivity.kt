package com.amisayem.chatdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Simple chat UI. No heavy library, no canvas, no shadow, no animation.
// Created by Ami Sayem

private val Bg = Color(0xFF101014)
private val Surface1 = Color(0xFF1B1B22)
private val BubbleIn = Color(0xFF24242E)
private val Orange = Color(0xFFF06423)
private val TextMain = Color(0xFFF5F3EF)
private val TextSoft = Color(0xFF9B978F)
private val Line = Color(0xFF26262F)

private data class ChatItem(
    val id: String,
    val name: String,
    val preview: String,
    val time: String,
    val unread: Int,
    val color: Color
)

private data class Msg(val text: String, val time: String, val mine: Boolean)

private val chats = listOf(
    ChatItem("nusrat", "Nusrat", "Kal dekha hobe to?", "9:32", 2, Color(0xFFF06423)),
    ChatItem("arif", "Arif", "Kobe ashba?", "9:41", 1, Color(0xFF2E7D6B)),
    ChatItem("tanvir", "Tanvir", "File ta pathiye dio", "Yesterday", 0, Color(0xFF3E6AE1)),
    ChatItem("priya", "Priya", "Voice message 0:42", "Yesterday", 3, Color(0xFF8E44AD)),
    ChatItem("rakib", "Rakib", "Okay, dekha hobe kal", "Mon", 0, Color(0xFFB7791F)),
    ChatItem("farhana", "Farhana", "Photo gula pathao", "Mon", 0, Color(0xFFC2185B))
)

private fun demoMessages(): List<Msg> = listOf(
    Msg("Assalamu alaikum", "9:28", false),
    Msg("Wa alaikum assalam", "9:29", true),
    Msg("Kemon acho?", "9:30", false),
    Msg("Alhamdulillah, valo. Tumi?", "9:31", true),
    Msg("Kal dekha hobe to?", "9:32", false)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Orange,
                    background = Bg,
                    surface = Surface1,
                    onBackground = TextMain,
                    onSurface = TextMain
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
                    ChatApp()
                }
            }
        }
    }
}

@Composable
private fun ChatApp() {
    var openChat by remember { mutableStateOf<ChatItem?>(null) }
    var messages by remember { mutableStateOf(chats.associate { it.id to demoMessages() }) }
    val chat = openChat
    if (chat == null) {
        ChatList(onOpen = { openChat = it })
    } else {
        ChatDetail(
            chat = chat,
            messages = messages[chat.id].orEmpty(),
            onBack = { openChat = null },
            onSend = { text ->
                messages = messages + (chat.id to (messages[chat.id].orEmpty() + Msg(text, "Now", true)))
            }
        )
    }
}

@Composable
private fun Avatar(name: String, color: Color, size: Int = 52) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(name.take(1), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun ChatList(onOpen: (ChatItem) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Chats", color = TextMain, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Box(
                modifier = Modifier.size(40.dp).clip(CircleShape).background(Orange),
                contentAlignment = Alignment.Center
            ) {
                Text("+", color = Color.White, fontSize = 22.sp)
            }
        }
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(chats, key = { it.id }) { chat ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpen(chat) }
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Avatar(chat.name, chat.color)
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(chat.name, color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(3.dp))
                        Text(chat.preview, color = TextSoft, fontSize = 14.sp, maxLines = 1)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            chat.time,
                            color = if (chat.unread > 0) Orange else TextSoft,
                            fontSize = 12.sp
                        )
                        if (chat.unread > 0) {
                            Spacer(Modifier.height(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(Orange),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    chat.unread.toString(),
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 86.dp, end = 20.dp)
                        .height(1.dp)
                        .background(Line)
                )
            }
        }
        Text(
            "Created by Ami Sayem",
            color = TextSoft,
            fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(vertical = 14.dp)
        )
    }
}

@Composable
private fun ChatDetail(
    chat: ChatItem,
    messages: List<Msg>,
    onBack: () -> Unit,
    onSend: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.scrollToItem(messages.lastIndex)
    }
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "←",
                color = TextMain,
                fontSize = 22.sp,
                modifier = Modifier.clickable { onBack() }.padding(end = 14.dp)
            )
            Avatar(chat.name, chat.color, size = 42)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(chat.name, color = TextMain, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Text("online now", color = Color(0xFF4CAF7D), fontSize = 12.sp)
            }
            Text("Call", color = TextSoft, fontSize = 15.sp)
            Spacer(Modifier.width(18.dp))
            Text("Video", color = TextSoft, fontSize = 15.sp)
        }
        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Line))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { Spacer(Modifier.height(6.dp)) }
            items(messages) { msg -> MessageBubble(msg) }
            item { Spacer(Modifier.height(6.dp)) }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Surface1)
                    .border(1.dp, Line, RoundedCornerShape(24.dp))
                    .padding(horizontal = 16.dp, vertical = 13.dp)
            ) {
                if (input.isEmpty()) {
                    Text("Message...", color = TextSoft, fontSize = 15.sp)
                }
                BasicTextField(
                    value = input,
                    onValueChange = { input = it },
                    textStyle = TextStyle(color = TextMain, fontSize = 15.sp),
                    cursorBrush = SolidColor(Orange),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.width(10.dp))
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(Orange)
                    .clickable {
                        val text = input.trim()
                        if (text.isNotEmpty()) {
                            onSend(text)
                            input = ""
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text("↑", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun MessageBubble(msg: Msg) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.mine) Arrangement.End else Arrangement.Start
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 300.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = if (msg.mine) 18.dp else 4.dp,
                        bottomEnd = if (msg.mine) 4.dp else 18.dp
                    )
                )
                .background(if (msg.mine) Orange else BubbleIn)
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Text(msg.text, color = Color.White, fontSize = 16.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                if (msg.mine) "${msg.time} ✓✓" else msg.time,
                color = Color(0xFFCFCBC4),
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}
