package com.amisayem.chatdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Simple Ticket chat UI. No heavy library: only Compose + Material3 basics.
// Created by Ami Sayem

private val Paper = Color(0xFFF6F1E7)
private val Card = Color(0xFFFFFCF5)
private val Ink = Color(0xFF23201C)
private val Grey = Color(0xFF8A8175)
private val Orange = Color(0xFFE85D1F)
private val StubGrey = Color(0xFFD8D0C2)

private data class ChatItem(
    val id: String,
    val name: String,
    val preview: String,
    val time: String,
    val unread: Boolean
)

private data class Msg(
    val text: String,
    val time: String,
    val mine: Boolean
)

private val chats = listOf(
    ChatItem("nusrat", "Nusrat", "Ticket concept ta dekho", "9:32", true),
    ChatItem("arif", "Arif", "Kobe ashba?", "9:41", true),
    ChatItem("tanvir", "Tanvir", "File ta pathiye dio", "Yesterday", false),
    ChatItem("priya", "Priya", "Voice message 0:42", "Yesterday", true),
    ChatItem("rakib", "Rakib", "Okay, dekha hobe kal", "Mon", false),
    ChatItem("farhana", "Farhana", "Photo gula pathao", "Mon", false)
)

private fun demoMessages(name: String): List<Msg> = listOf(
    Msg("Assalamu alaikum", "9:28", false),
    Msg("Wa alaikum assalam", "9:29", true),
    Msg("Prottek kotha ekta ticket", "9:30", false),
    Msg("Stub ta rekhe dilam", "9:31", true),
    Msg("Kal dekha hobe, $name", "9:32", false)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Orange,
                    background = Paper,
                    surface = Card,
                    onBackground = Ink,
                    onSurface = Ink
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
                    TicketChatApp()
                }
            }
        }
    }
}

@Composable
private fun TicketChatApp() {
    var openChat by remember { mutableStateOf<ChatItem?>(null) }
    var messages by remember {
        mutableStateOf(chats.associate { it.id to demoMessages(it.name) })
    }

    val chat = openChat
    if (chat == null) {
        ChatListScreen(onOpen = { openChat = it })
    } else {
        ChatDetailScreen(
            chat = chat,
            messages = messages[chat.id].orEmpty(),
            onBack = { openChat = null },
            onSend = { text ->
                val updated = messages[chat.id].orEmpty() + Msg(text, "Now", true)
                messages = messages + (chat.id to updated)
            }
        )
    }
}

@Composable
private fun ChatListScreen(onOpen: (ChatItem) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(28.dp))
        Text("FRIDAY — 25 DEC", color = Grey, fontSize = 11.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Chats", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
            Text("+ New", color = Orange, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(chats) { chat ->
                ChatTicket(chat = chat, onClick = { onOpen(chat) })
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 18.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text("Chats", color = Orange, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Text("People", color = Grey, fontSize = 15.sp)
            Text("Calls", color = Grey, fontSize = 15.sp)
        }
        Text(
            "Created by Ami Sayem",
            color = Grey,
            fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 14.dp)
        )
    }
}

@Composable
private fun ChatTicket(chat: ChatItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(92.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Card)
            .border(1.dp, Color(0xFFE7DECF), RoundedCornerShape(14.dp))
            .clickable { onClick() }
    ) {
        // Stub
        Column(
            modifier = Modifier
                .width(62.dp)
                .fillMaxHeight()
                .background(if (chat.unread) Orange else StubGrey)
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "CHAT",
                color = if (chat.unread) Color.White else Grey,
                fontSize = 10.sp,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold
            )
            Barcode(color = if (chat.unread) Color.White else Grey)
        }

        Perforation()

        Column(
            modifier = Modifier.weight(1f).padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(chat.name, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    chat.time,
                    color = if (chat.unread) Orange else Grey,
                    fontSize = 13.sp,
                    fontWeight = if (chat.unread) FontWeight.SemiBold else FontWeight.Normal
                )
            }
            Spacer(Modifier.height(5.dp))
            Text(chat.preview, color = Grey, fontSize = 14.sp, maxLines = 1)
        }
    }
}

@Composable
private fun Barcode(color: Color) {
    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        listOf(2, 1, 3, 1, 2, 1, 3, 2).forEach { w ->
            Box(
                modifier = Modifier
                    .width(w.dp)
                    .height(22.dp)
                    .background(color)
            )
        }
    }
}

@Composable
private fun Perforation() {
    Box(modifier = Modifier.width(14.dp).fillMaxHeight()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawLine(
                color = Color(0xFFCFC4B0),
                start = Offset(size.width / 2, 8f),
                end = Offset(size.width / 2, size.height - 8f),
                strokeWidth = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
            )
        }
        Box(
            modifier = Modifier
                .size(14.dp)
                .offset(y = (-7).dp)
                .align(Alignment.TopCenter)
                .clip(CircleShape)
                .background(Paper)
        )
        Box(
            modifier = Modifier
                .size(14.dp)
                .offset(y = 7.dp)
                .align(Alignment.BottomCenter)
                .clip(CircleShape)
                .background(Paper)
        )
    }
}

@Composable
private fun ChatDetailScreen(
    chat: ChatItem,
    messages: List<Msg>,
    onBack: () -> Unit,
    onSend: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "←",
                color = Ink,
                fontSize = 22.sp,
                modifier = Modifier.clickable { onBack() }.padding(end = 14.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(chat.name, color = Ink, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Text("● online now", color = Grey, fontSize = 12.sp)
            }
            Text("Call", color = Grey, fontSize = 15.sp)
            Spacer(Modifier.width(18.dp))
            Text("Video", color = Grey, fontSize = 15.sp)
        }

        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFE7DECF)))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item { Spacer(Modifier.height(8.dp)) }
            items(messages) { msg ->
                MessageTicket(chatName = chat.name, msg = msg)
            }
            item {
                Text(
                    "${chat.name} is writing...",
                    color = Grey,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("+", color = Grey, fontSize = 22.sp)
            Spacer(Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Card)
                    .border(1.dp, Color(0xFFE7DECF), RoundedCornerShape(24.dp))
                    .padding(horizontal = 16.dp, vertical = 13.dp)
            ) {
                if (input.isEmpty()) {
                    Text("Write a message...", color = Grey, fontSize = 15.sp)
                }
                BasicTextField(
                    value = input,
                    onValueChange = { input = it },
                    textStyle = TextStyle(color = Ink, fontSize = 15.sp),
                    cursorBrush = SolidColor(Orange),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.width(12.dp))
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
private fun MessageTicket(chatName: String, msg: Msg) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.mine) Arrangement.End else Arrangement.Start
    ) {
        Row(
            modifier = Modifier
                .widthIn(max = 320.dp)
                .height(IntrinsicSize.Min)
                .clip(RoundedCornerShape(14.dp))
                .background(if (msg.mine) Ink else Card)
                .border(
                    1.dp,
                    if (msg.mine) Ink else Color(0xFFE7DECF),
                    RoundedCornerShape(14.dp)
                )
        ) {
            if (!msg.mine) {
                StubLabel(text = chatName.uppercase())
                Perforation()
            }
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp)) {
                Text(
                    msg.text,
                    color = if (msg.mine) Color.White else Ink,
                    fontSize = 16.sp
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    if (msg.mine) "${msg.time}  ✓✓" else msg.time,
                    color = if (msg.mine) Color(0xFFB9B0A2) else Grey,
                    fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.End)
                )
            }
            if (msg.mine) {
                Perforation()
                StubLabel(text = "YOU")
            }
        }
    }
}

@Composable
private fun StubLabel(text: String) {
    Box(
        modifier = Modifier
            .width(38.dp)
            .fillMaxHeight()
            .background(Orange),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            color = Color.White,
            fontSize = 10.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            modifier = Modifier.graphicsLayer { rotationZ = -90f }
        )
    }
}
