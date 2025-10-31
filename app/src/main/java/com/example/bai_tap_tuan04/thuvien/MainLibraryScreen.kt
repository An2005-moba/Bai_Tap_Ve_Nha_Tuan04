package com.example.bai_tap_tuan04.thuvien

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// 1. Định nghĩa các "địa chỉ" (route) cho màn hình
sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object QuanLy : Screen("quan_ly", "Quản lý", Icons.Default.Home)
    object DsSach : Screen("ds_sach", "DS Sách", Icons.Default.List)
    object SinhVien : Screen("sinh_vien", "Sinh viên", Icons.Default.Person)
}

// 2. Danh sách các màn hình cho bottom bar
val bottomBarItems = listOf(
    Screen.QuanLy,
    Screen.DsSach,
    Screen.SinhVien,
)

@Composable
fun MainLibraryScreen() {
    // 3. Tạo đối tượng NavController
    val navController = rememberNavController()

    // 4. Dùng Scaffold để tạo khung sườn
    Scaffold(
        bottomBar = {
            // 5. Tạo Bottom Navigation Bar
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomBarItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            // 6. Gửi "thông điệp" navigate khi nhấn vào
                            navController.navigate(screen.route) {
                                // Pop up to the start destination of the graph to
                                // avoid building up a large stack of destinations
                                // on the back stack as users select items
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Avoid multiple copies of the same destination when
                                // reselecting the same item
                                launchSingleTop = true
                                // Restore state when reselecting a previously selected item
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // 7. Tạo NavHost (nơi hiển thị nội dung của 3 màn hình)
        NavHost(
            navController,
            startDestination = Screen.QuanLy.route, // Bắt đầu ở màn hình Quản lý
            Modifier.padding(innerPadding)
        ) {
            composable(Screen.QuanLy.route) { QuanLyScreen() }
            composable(Screen.DsSach.route) { DsSachScreen() }
            composable(Screen.SinhVien.route) { SinhVienScreen() }
        }
    }
}