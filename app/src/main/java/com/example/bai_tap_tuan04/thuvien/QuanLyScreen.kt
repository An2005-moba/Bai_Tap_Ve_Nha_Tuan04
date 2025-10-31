package com.example.bai_tap_tuan04.thuvien

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun QuanLyScreen() {

    // --- QUẢN LÝ TRẠNG THÁI (STATE) ---
    // 1. Tạo một "state" (trạng thái) để lưu chỉ số (index) của sinh viên đang xem.
    // Bắt đầu bằng 0 (sinh viên đầu tiên).
    var currentStudentIndex by remember { mutableStateOf(0) }

    // 2. Lấy ra đối tượng Sinh viên (Student) từ LibraryManager dựa trên chỉ số.
    // Đây chính là "OOP": chúng ta lấy một đối tượng từ lớp quản lý.
    val currentStudent = LibraryManager.danhSachSV[currentStudentIndex]

    // --- GIAO DIỆN (UI) ---
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Tiêu đề ---
        Text(
            text = "Hệ thống Quản lý Thư viện",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- Khu vực Sinh viên ---
        Text(
            text = "Sinh viên",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // TextField để hiển thị tên, readOnly = true nghĩa là không thể sửa
            OutlinedTextField(
                value = currentStudent.tenSV,
                onValueChange = {}, // Không làm gì khi thay đổi
                readOnly = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))

            // Nút "Thay đổi"
            Button(onClick = {
                // 3. Khi nhấn, thay đổi "state"
                // Lấy chỉ số tiếp theo, nếu hết thì quay về 0
                currentStudentIndex = (currentStudentIndex + 1) % LibraryManager.danhSachSV.size
                // Giao diện sẽ TỰ ĐỘNG CẬP NHẬT (recompose)
            }) {
                Text(text = "Thay đổi")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- Khu vực Danh sách sách ---
        Text(
            text = "Danh sách sách",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        // Card (Cái khung màu xám)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f), // Tự động co giãn
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.3f))
        ) {
            // 4. Kiểm tra xem sinh viên này có mượn sách nào không
            if (currentStudent.danhSachMuon.isEmpty()) {
                // Nếu không, hiển thị thông báo (Giống sinh viên C)
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Bạn chưa mượn quyển sách nào.\nNhấn 'Thêm' để bắt đầu hành trình đọc sách!",
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                // Nếu có, hiển thị danh sách (LazyColumn)
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // 5. Lặp qua danh sách sách MÀ SINH VIÊN ĐÃ MƯỢN
                    items(currentStudent.danhSachMuon) { book ->
                        // Gọi Composable BookRow (định nghĩa ở dưới)
                        BookRow(book = book)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Nút Thêm ---
        Button(
            onClick = { /* Sẽ xử lý logic ở bước sau */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(text = "Thêm", fontSize = 16.sp)
        }
    }
} // <--- DẤU NGOẶC QUAN TRỌNG NÀY BẠN ĐÃ COPY THIẾU

/**
 * Đây là một Composable (Đối tượng UI) riêng
 * để hiển thị 1 dòng sách với Checkbox.
 * Điều này giúp code ở trên gọn gàng hơn (OOP: Single Responsibility)
 */
@Composable
fun BookRow(book: Book) {
    // Mỗi dòng sách có "state" riêng để quản lý checkbox
    var isChecked by remember { mutableStateOf(true) } // Mặc định là đã check

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = isChecked,
            onCheckedChange = { newState ->
                isChecked = newState
                // TODO: Cập nhật lại logic mượn/trả sách ở đây
            }
        )
        Text(
            text = book.tenSach,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}