package com.amisayem.chatdemo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amisayem.chatdemo.model.ChatMessage
import com.amisayem.chatdemo.model.Contact
import com.amisayem.chatdemo.model.MessageStatus
import com.amisayem.chatdemo.ui.theme.ChatColors

@Composable
fun Avatar(contact: Contact, sizeDp: Int = 52, showOnline: Boolean = true) {
    Box(modifier = Modifier.size(sizeDp.dp)) {
        Box(
            modifier = Modifier
                .size(sizeDp.dp)
                .clip(CircleShape)
                .background(Color(contact.avatarColor)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = contact.initials,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        if (showOnline && contact.isOnline) {
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(ChatColors.onlineDot)
                    .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
                    .align(Alignment.BottomEnd)
            )
        }
    }
}

@Composable
fun StatusAvatar(contact: Contact) {
    // Green ring = premium status look, same as real chat apps.
    Box(
        modifier = Modifier
            .size(60.dp)
            .clip(CircleShape)
            .border(2.dp, ChatColors.statusRing, CircleShape)
            .padding(3.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(Color(contact.avatarColor)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = contact.initials,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun DateChip(label: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun MessageBubble(message: ChatMessage, isDark: Boolean) {
    val bubbleColor = if (message.isMine) {
        if (isDark) ChatColors.outgoingBubbleDark else ChatColors.outgoingBubbleLight
    } else {
        if (isDark) ChatColors.incomingBubbleDark else ChatColors.incomingBubbleLight
    }
    val shape = if (message.isMine) {
        RoundedCornerShape(16.dp, 16.dp, 4.dp, 16.dp)
    } else {
        RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp)
    }
    Column(
        modifier = Modifier
            .widthIn(max = 300.dp)
            .clip(shape)
            .background(bubbleColor)
            .padding(start = 12.dp, end = 8.dp, top = 8.dp, bottom = 6.dp)
    ) {
        Text(
            text = message.text,
            fontSize = 15.sp,
            lineHeight = 21.sp,
            color = if (message.isMine && isDark) Color(0xFFE9EDEF) else MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = message.time,
                fontSize = 11.sp,
                color = if (message.isMine && isDark) Color(0xFFB9C4BC) else MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (message.isMine) {
                Spacer(modifier = Modifier.width(4.dp))
                val icon = if (message.status == MessageStatus.READ) Icons.Filled.DoneAll else Icons.Filled.Done
                val tint = if (message.status == MessageStatus.READ) ChatColors.readTick else MaterialTheme.colorScheme.onSurfaceVariant
                Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = tint)
            }
        }
    }
}

@Composable
fun TypingBubble() {
    // Static dots — no animation API, so it always compiles.
    // The bubble + dots still read as a typing indicator.
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onSurfaceVariant)
            )
            if (index < 2) Spacer(modifier = Modifier.width(4.dp))
        }
    }
}
