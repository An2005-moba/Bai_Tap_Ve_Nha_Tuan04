package com.example.bai_tap_tuan04.thuvien

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SinhVienScreen() {

    // Lấy danh sách TẤT CẢ sinh viên từ đối tượng quản lý
    val tatCaSinhVien = LibraryManager.danhSachSV

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Tiêu đề ---
        Text(
            text = "Danh Sách Sinh Viên",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- Danh sách sinh viên (LazyColumn) ---
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Lặp qua toàn bộ sinh viên và hiển thị
            items(tatCaSinhVien) { student ->
                SinhVienRow(student = student)
            }
        }
    }
}

/**
 * Composable riêng để hiển thị một dòng sinh viên
 */
@Composable
fun SinhVienRow(student: Student) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = student.tenSV,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Mã SV: ${student.id}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "Đã mượn: ${student.danhSachMuon.size} cuốn", // Hiển thị số sách đã mượn
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}