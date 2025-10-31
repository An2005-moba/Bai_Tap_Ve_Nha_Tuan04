package com.example.bai_tap_tuan04.dataflow

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults // Thêm import
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign // Thêm import
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.bai_tap_tuan04.R
import com.example.bai_tap_tuan04.ui.theme.Bai_Tap_Tuan04Theme

// Định nghĩa màu xanh da trời
private val SkyBlue = Color(0xFF007AFF)

@Composable
fun ResetPasswordScreen(navController: NavController, email: String) {

    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f)
        ) {
            // --- Nút Back ---
            Row(modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = {
                    navController.popBackStack() // Quay lại màn hình Verify
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Logo UTH
            Image(
                painter = painterResource(id = R.drawable.uth_logo),
                contentDescription = "UTH Logo",
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))

            // --- THAY ĐỔI 1: Màu chữ SmartTasks ---
            Text(
                text = "SmartTasks",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = SkyBlue // Đổi thành màu xanh da trời
            )

            Spacer(modifier = Modifier.height(50.dp))

            // --- THAY ĐỔI 2: Căn giữa cụm text ---
            Text(
                text = "Create new password",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center // Căn giữa
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your new password must be different from previously used password",
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center // Căn giữa
            )
            // --- Kết thúc thay đổi 2 ---

            Spacer(modifier = Modifier.height(24.dp))

            // --- Ô nhập Mật khẩu ---
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Ô nhập Xác nhận Mật khẩu ---
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Confirm Password") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )
        }

        // --- THAY ĐỔI 3: Màu nút Next ---
        Button(
            onClick = {
                navController.navigate("confirm/$email/$password")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            // Thêm màu cho nút
            colors = ButtonDefaults.buttonColors(containerColor = SkyBlue)
        ) {
            Text(text = "Next", fontSize = 18.sp)
        }
        // --- Kết thúc thay đổi 3 ---
    }
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun PreviewResetPasswordScreen() {
    Bai_Tap_Tuan04Theme {
        ResetPasswordScreen(navController = rememberNavController(), email = "test@gmail.com")
    }
}