package com.amisayem.chatdemo

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Chithi — a letter-slip chat UI.
// Receiver writes on cream paper, sender on charcoal paper.
// No heavy library, no image loading, no endless animation: it stays light.
// Created by Ami Sayem

private val Ink = Color(0xFF12100E)
private val InkSoft = Color(0xFF1C1814)
private val CharcoalSlip = Color(0xFF292420)
private val Paper = Color(0xFFF3EAD8)
private val PaperDim = Color(0xFFE7DCC4)
private val PaperText = Color(0xFF292219)
private val PaperSoft = Color(0xFF7A6F5C)
private val CreamText = Color(0xFFF5EFE2)
private val CreamSoft = Color(0xFFA79C8A)
private val Wax = Color(0xFFE85D1F)
private val Online = Color(0xFF3FA46A)

private data class ChatItem(
    val id: String,
    val name: String,
    val preview: String,
    val time: String,
    val unread: Int,
    val color: Color,
    val online: Boolean
)

private data class Msg(val text: String, val time: String, val mine: Boolean)

private fun initialChats() = listOf(
    ChatItem("nusrat", "Nusrat", "Kal dekha hobe to?", "9:32 AM", 2, Color(0xFFC2542B), true),
    ChatItem("arif", "Arif", "Bike ta thik hoiche?", "9:41 AM", 1, Color(0xFF2E7D6B), true),
    ChatItem("priya", "Priya", "Photo gula pathiyechi, dekho", "8:15 AM", 3, Color(0xFF7C4A8C), false),
    ChatItem("tanvir", "Tanvir", "File ta pathiye dio", "Yesterday", 0, Color(0xFF3E5FA3), false),
    ChatItem("farhana", "Farhana", "Amma bollo bashay ashte", "Yesterday", 0, Color(0xFFB03A5B), true),
    ChatItem("rakib", "Rakib", "Okay, dekha hobe kal", "Monday", 0, Color(0xFF9A7418), false),
    ChatItem("imran", "Imran", "Match ta dekhla?", "Sunday", 0, Color(0xFF5C7247), false)
)

private fun thread(vararg lines: Triple<String, String, Boolean>): List<Msg> =
    lines.map { Msg(it.first, it.second, it.third) }

private fun initialMessages(): Map<String, List<Msg>> = mapOf(
    "nusrat" to thread(
        Triple("Assalamu alaikum", "9:24 AM", false),
        Triple("Wa alaikum assalam. Kemon acho?", "9:26 AM", true),
        Triple("Alhamdulillah valo. Tumi?", "9:28 AM", false),
        Triple("Ami o valo. Kal free acho?", "9:30 AM", true),
        Triple("Ha, bikal er dike free.", "9:31 AM", false),
        Triple("Kal dekha hobe to?", "9:32 AM", false)
    ),
    "arif" to thread(
        Triple("Garage theke phone dichilo?", "9:35 AM", true),
        Triple("Ha, ekhn matro ashlam.", "9:39 AM", false),
        Triple("Bike ta thik hoiche?", "9:41 AM", false)
    ),
    "priya" to thread(
        Triple("Chobi gula valo ashche?", "8:02 AM", true),
        Triple("Khub sundor hoiche!", "8:10 AM", false),
        Triple("Photo gula pathiyechi, dekho", "8:15 AM", false)
    ),
    "tanvir" to thread(
        Triple("Project er file ready?", "6:12 PM", false),
        Triple("Ha, rat e pathiye dibo.", "6:20 PM", true),
        Triple("File ta pathiye dio", "6:21 PM", false)
    ),
    "farhana" to thread(
        Triple("Bashay kobe ashba?", "4:05 PM", false),
        Triple("Shukrobar in sha Allah.", "4:18 PM", true),
        Triple("Amma bollo bashay ashte", "4:19 PM", false)
    ),
    "rakib" to thread(
        Triple("Kal adda hobe?", "7:44 PM", true),
        Triple("Okay, dekha hobe kal", "7:50 PM", false)
    ),
    "imran" to thread(
        Triple("Match ta dekhla?", "11:02 PM", false)
    )
)

private val demoReplies = listOf(
    "Bujhlam, thik ache.",
    "Ha ha, ekdom thik bolcho.",
    "Accha, pore kotha boli?",
    "Valo laglo shune.",
    "Thik ache, janiye dio."
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Wax,
                    background = Ink,
                    surface = InkSoft,
                    onBackground = CreamText,
                    onSurface = CreamText
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
                    ChatApp()
                }
            }
        }
    }
}

@Composable
private fun ChatApp() {
    val chats = remember { mutableStateOf(initialChats()) }
    val messages = remember { mutableStateOf(initialMessages()) }
    val openId = remember { mutableStateOf<String?>(null) }
    val typingId = remember { mutableStateOf<String?>(null) }
    val replyCount = remember { mutableStateOf(0) }
    val handler = remember { Handler(Looper.getMainLooper()) }

    fun updateChat(id: String, moveTop: Boolean, change: (ChatItem) -> ChatItem) {
        val updated = chats.value.map { if (it.id == id) change(it) else it }
        chats.value = if (moveTop) {
            updated.sortedByDescending { it.id == id }
        } else {
            updated
        }
    }

    fun openChat(chat: ChatItem) {
        openId.value = chat.id
        updateChat(chat.id, moveTop = false) { it.copy(unread = 0) }
    }

    fun send(chatId: String, text: String) {
        messages.value = messages.value +
            (chatId to (messages.value[chatId].orEmpty() + Msg(text, "Now", true)))
        updateChat(chatId, moveTop = true) {
            it.copy(preview = text, time = "Now", unread = 0)
        }
        handler.postDelayed({ typingId.value = chatId }, 650)
        handler.postDelayed({
            val reply = demoReplies[replyCount.value % demoReplies.size]
            replyCount.value += 1
            typingId.value = null
            messages.value = messages.value +
                (chatId to (messages.value[chatId].orEmpty() + Msg(reply, "Now", false)))
            val isOpen = openId.value == chatId
            updateChat(chatId, moveTop = true) {
                it.copy(
                    preview = reply,
                    time = "Now",
                    unread = if (isOpen) 0 else it.unread + 1
                )
            }
        }, 2100)
    }

    val current = chats.value.firstOrNull { it.id == openId.value }
    BackHandler(enabled = current != null) { openId.value = null }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF1A1511), Ink, Color(0xFF0E0C0A))
                )
            )
    ) {
        if (current == null) {
            Home(chats = chats.value, onOpen = { openChat(it) })
        } else {
            Detail(
                chat = current,
                messages = messages.value[current.id].orEmpty(),
                typing = typingId.value == current.id,
                onBack = { openId.value = null },
                onSend = { send(current.id, it) }
            )
        }
    }
}

@Composable
private fun StampAvatar(
    name: String,
    color: Color,
    size: Int,
    online: Boolean,
    dotBorder: Color
) {
    Box(modifier = Modifier.size(size.dp)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(7.dp))
                .background(color)
                .border(1.5.dp, Paper.copy(alpha = 0.85f), RoundedCornerShape(7.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                name.take(1),
                color = Color.White,
                fontFamily = FontFamily.Serif,
                fontSize = (size / 2).sp,
                fontWeight = FontWeight.Bold
            )
        }
        if (online) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 3.dp, y = 3.dp)
                    .size(13.dp)
                    .clip(CircleShape)
                    .background(Online)
                    .border(2.dp, dotBorder, CircleShape)
            )
        }
    }
}

@Composable
private fun Home(chats: List<ChatItem>, onOpen: (ChatItem) -> Unit) {
    val unreadTotal = chats.sumOf { it.unread }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 22.dp, bottom = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Chithi",
                    color = CreamText,
                    fontFamily = FontFamily.Serif,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    if (unreadTotal > 0) "$unreadTotal new letters waiting" else "All letters read",
                    color = CreamSoft,
                    fontSize = 13.sp
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .border(1.dp, CreamSoft.copy(alpha = 0.35f), RoundedCornerShape(50))
                    .padding(horizontal = 13.dp, vertical = 7.dp)
            ) {
                Text("Today", color = CreamText, fontSize = 12.sp, letterSpacing = 1.sp)
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                start = 20.dp, end = 20.dp, top = 14.dp, bottom = 10.dp
            ),
            verticalArrangement = Arrangement.spacedBy(13.dp)
        ) {
            itemsIndexed(chats, key = { _, chat -> chat.id }) { index, chat ->
                LetterSlip(chat = chat, tilt = if (index % 2 == 0) -0.55f else 0.55f) {
                    onOpen(chat)
                }
            }
        }

        Text(
            "Created by Ami Sayem  ·  demo inbox",
            color = CreamSoft.copy(alpha = 0.75f),
            fontSize = 11.sp,
            letterSpacing = 0.8.sp,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
private fun LetterSlip(chat: ChatItem, tilt: Float, onClick: () -> Unit) {
    val shape = RoundedCornerShape(topStart = 6.dp, topEnd = 18.dp, bottomEnd = 18.dp, bottomStart = 18.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { rotationZ = tilt }
            .shadow(7.dp, shape)
            .clip(shape)
            .background(Paper)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            StampAvatar(chat.name, chat.color, size = 52, online = chat.online, dotBorder = Paper)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    chat.name,
                    color = PaperText,
                    fontFamily = FontFamily.Serif,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    chat.preview,
                    color = if (chat.unread > 0) PaperText else PaperSoft,
                    fontSize = 14.sp,
                    fontWeight = if (chat.unread > 0) FontWeight.SemiBold else FontWeight.Normal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(10.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    chat.time,
                    color = if (chat.unread > 0) Wax else PaperSoft,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(8.dp))
                if (chat.unread > 0) {
                    Box(
                        modifier = Modifier
                            .size(23.dp)
                            .clip(CircleShape)
                            .background(Wax)
                            .border(1.5.dp, PaperDim, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            chat.unread.toString(),
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Spacer(Modifier.height(23.dp))
                }
            }
        }
    }
}

@Composable
private fun Detail(
    chat: ChatItem,
    messages: List<Msg>,
    typing: Boolean,
    onBack: () -> Unit,
    onSend: (String) -> Unit
) {
    var input = remember(chat.id) { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, typing) {
        val target = messages.size + if (typing) 1 else 0
        if (target > 0) listState.scrollToItem(target)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircleIconButton(onClick = onBack, back = true)
            Spacer(Modifier.width(13.dp))
            StampAvatar(chat.name, chat.color, size = 44, online = chat.online, dotBorder = Ink)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    chat.name,
                    color = CreamText,
                    fontFamily = FontFamily.Serif,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    when {
                        typing -> "typing…"
                        chat.online -> "online now"
                        else -> "last seen recently"
                    },
                    color = if (chat.online || typing) Online else CreamSoft,
                    fontSize = 12.5.sp
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(CreamSoft.copy(alpha = 0.16f))
        )

        Box(modifier = Modifier.weight(1f)) {
            // The thread the letters hang from.
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(Paper.copy(alpha = 0.055f))
            )
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(InkSoft)
                                .border(1.dp, CreamSoft.copy(alpha = 0.22f), RoundedCornerShape(50))
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Text(
                                "TODAY",
                                color = CreamSoft,
                                fontSize = 10.5.sp,
                                letterSpacing = 1.6.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
                itemsIndexed(messages) { index, msg ->
                    val grouped = index > 0 && messages[index - 1].mine == msg.mine
                    Box(modifier = Modifier.padding(top = if (grouped) 0.dp else 9.dp)) {
                        MessageSlip(msg)
                    }
                }
                if (typing) {
                    item {
                        Box(modifier = Modifier.padding(top = 9.dp)) {
                            MessageSlip(Msg("typing…", "", mine = false))
                        }
                    }
                }
                item { Spacer(Modifier.height(14.dp)) }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .shadow(5.dp, RoundedCornerShape(26.dp))
                    .clip(RoundedCornerShape(26.dp))
                    .background(Paper)
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            ) {
                if (input.value.isEmpty()) {
                    Text("Write a letter…", color = PaperSoft, fontSize = 15.sp)
                }
                BasicTextField(
                    value = input.value,
                    onValueChange = { input.value = it },
                    textStyle = TextStyle(color = PaperText, fontSize = 15.5.sp),
                    cursorBrush = SolidColor(Wax),
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.width(10.dp))
            val canSend = input.value.isNotBlank()
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(if (canSend) Wax else CharcoalSlip)
                    .clickable(enabled = canSend) {
                        onSend(input.value.trim())
                        input.value = ""
                    },
                contentAlignment = Alignment.Center
            ) {
                ArrowIcon(up = true, color = if (canSend) Color.White else CreamSoft)
            }
        }
    }
}

@Composable
private fun MessageSlip(msg: Msg) {
    val shape = if (msg.mine) {
        RoundedCornerShape(topStart = 18.dp, topEnd = 5.dp, bottomEnd = 18.dp, bottomStart = 18.dp)
    } else {
        RoundedCornerShape(topStart = 5.dp, topEnd = 18.dp, bottomEnd = 18.dp, bottomStart = 18.dp)
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.mine) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .widthIn(min = 96.dp, max = 302.dp)
                .shadow(4.dp, shape)
                .clip(shape)
                .background(if (msg.mine) CharcoalSlip else Paper)
                .then(
                    if (msg.mine) {
                        Modifier.border(1.dp, CreamSoft.copy(alpha = 0.18f), shape)
                    } else {
                        Modifier
                    }
                )
        ) {
            Column(modifier = Modifier.padding(start = 15.dp, end = 15.dp, top = 11.dp, bottom = 9.dp)) {
                Text(
                    msg.text,
                    color = if (msg.mine) CreamText else PaperText,
                    fontSize = 15.5.sp,
                    lineHeight = 21.sp
                )
                if (msg.time.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.align(Alignment.End),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (msg.mine) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(Wax)
                            )
                            Spacer(Modifier.width(6.dp))
                        }
                        Text(
                            if (msg.mine) "${msg.time}  ✓✓" else msg.time,
                            color = if (msg.mine) CreamSoft else PaperSoft,
                            fontSize = 10.5.sp
                        )
                    }
                }
            }
            FoldCorner(
                mine = msg.mine,
                color = if (msg.mine) Color(0xFF3A332B) else PaperDim,
                modifier = Modifier.align(if (msg.mine) Alignment.TopEnd else Alignment.TopStart)
            )
        }
    }
}

@Composable
private fun FoldCorner(mine: Boolean, color: Color, modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .size(15.dp)
            .graphicsLayer { scaleX = if (mine) -1f else 1f }
    ) {
        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(size.width, 0f)
            lineTo(0f, size.height)
            close()
        }
        drawPath(path, color)
    }
}

@Composable
private fun CircleIconButton(onClick: () -> Unit, back: Boolean) {
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(InkSoft)
            .border(1.dp, CreamSoft.copy(alpha = 0.2f), CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        ArrowIcon(up = false, color = CreamText)
    }
}

@Composable
private fun ArrowIcon(up: Boolean, color: Color) {
    Canvas(modifier = Modifier.size(20.dp)) {
        val stroke = 2.4.dp.toPx()
        if (up) {
            drawLine(color, Offset(size.width / 2, size.height * 0.82f), Offset(size.width / 2, size.height * 0.2f), stroke, StrokeCap.Round)
            drawLine(color, Offset(size.width * 0.24f, size.height * 0.44f), Offset(size.width / 2, size.height * 0.18f), stroke, StrokeCap.Round)
            drawLine(color, Offset(size.width * 0.76f, size.height * 0.44f), Offset(size.width / 2, size.height * 0.18f), stroke, StrokeCap.Round)
        } else {
            drawLine(color, Offset(size.width * 0.78f, size.height / 2), Offset(size.width * 0.24f, size.height / 2), stroke, StrokeCap.Round)
            drawLine(color, Offset(size.width * 0.46f, size.height * 0.24f), Offset(size.width * 0.22f, size.height / 2), stroke, StrokeCap.Round)
            drawLine(color, Offset(size.width * 0.46f, size.height * 0.76f), Offset(size.width * 0.22f, size.height / 2), stroke, StrokeCap.Round)
        }
    }
}
