package com.amisayem.chatdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.amisayem.chatdemo.ui.chatdetail.ChatDetailScreen
import com.amisayem.chatdemo.ui.chatdetail.ChatDetailViewModel
import com.amisayem.chatdemo.ui.chatlist.ChatListScreen
import com.amisayem.chatdemo.ui.chatlist.ChatListViewModel
import com.amisayem.chatdemo.ui.theme.ChatDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val dark = isSystemInDarkTheme()
            ChatDemoTheme(darkTheme = dark) {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "list") {
                    composable("list") {
                        val vm: ChatListViewModel = viewModel()
                        ChatListScreen(viewModel = vm, onChatClick = { id ->
                            navController.navigate("detail/$id")
                        })
                    }
                    composable(
                        route = "detail/{chatId}",
                        arguments = listOf(navArgument("chatId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val chatId = backStackEntry.arguments?.getString("chatId") ?: return@composable
                        val factory = remember(chatId) {
                            object : ViewModelProvider.Factory {
                                @Suppress("UNCHECKED_CAST")
                                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                    return ChatDetailViewModel(chatId) as T
                                }
                            }
                        }
                        val vm: ChatDetailViewModel = viewModel(factory = factory)
                        ChatDetailScreen(
                            viewModel = vm,
                            onBack = { navController.popBackStack() },
                            isDark = dark
                        )
                    }
                }
            }
        }
    }
}
