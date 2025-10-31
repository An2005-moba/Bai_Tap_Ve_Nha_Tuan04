package com.example.bai_tap_tuan04.dataflow

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults // Thêm import này
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign // Thêm import này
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
fun VerificationScreen(navController: NavController, email: String) {

    var code1 by remember { mutableStateOf("") }
    var code2 by remember { mutableStateOf("") }
    var code3 by remember { mutableStateOf("") }
    var code4 by remember { mutableStateOf("") }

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
            // --- Nút Back (Vẫn giữ nguyên) ---
            Row(modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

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
                text = "Verify Code",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center // Căn giữa
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Enter the the code we just sent you on your registered Email $email",
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center // Căn giữa
            )
            // --- Kết thúc thay đổi 2 ---

            Spacer(modifier = Modifier.height(24.dp))

            // --- Các ô nhập mã (Giữ nguyên) ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OtpCell(value = code1, onValueChange = { code1 = it })
                OtpCell(value = code2, onValueChange = { code2 = it })
                OtpCell(value = code3, onValueChange = { code3 = it })
                OtpCell(value = code4, onValueChange = { code4 = it })
            }
        }

        // --- THAY ĐỔI 3: Màu nút Next ---
        Button(
            onClick = {
                navController.navigate("reset_password/$email")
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

/**
 * Composable con (giống OOP) để tạo 1 ô nhập mã.
 * Giúp code ở trên gọn hơn.
 */
@Composable
fun RowScope.OtpCell(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = {
            if (it.length <= 1) {
                onValueChange(it)
            }
        },
        modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
        singleLine = true,
        textStyle = TextAlign.Center.let {
            MaterialTheme.typography.headlineSmall.copy(textAlign = it)
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun PreviewVerificationScreen() {
    Bai_Tap_Tuan04Theme {
        VerificationScreen(navController = rememberNavController(), email = "test@gmail.com")
    }
}