package com.example.bai_tap_tuan04.thuvien

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DsSachScreen() {

    // Lấy danh sách TẤT CẢ sách từ đối tượng quản lý
    val tatCaSach = LibraryManager.tatCaSach

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Tiêu đề ---
        Text(
            text = "Danh Sách Sách Thư Viện",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- Danh sách sách (LazyColumn) ---
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Lặp qua toàn bộ sách và hiển thị
            items(tatCaSach) { book ->
                ToanBoSachRow(book = book)
            }
        }
    }
}

/**
 * Composable riêng để hiển thị một dòng sách
 * (Tương tự BookRow nhưng cho màn hình này)
 */
@Composable
fun ToanBoSachRow(book: Book) {
    // State này chỉ để mô phỏng (TODO)
    // Sau này, 'isChecked' nên được lấy từ trạng thái
    // mượn/trả của sinh viên đang chọn.
    var isChecked by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // TODO: Logic của checkbox này sẽ phức tạp hơn,
        // nó phụ thuộc vào sinh viên nào đang được chọn ở màn hình Quản Lý
        Checkbox(
            checked = isChecked,
            onCheckedChange = { isChecked = it }
        )
        Text(
            text = book.tenSach,
            fontSize = 18.sp,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}