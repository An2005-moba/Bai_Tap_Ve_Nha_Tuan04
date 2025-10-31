package com.example.bai_tap_tuan04.thuvien

// Đây là "khuôn mẫu" (Class) cho đối tượng Sinh Viên (Student)
data class Student(
    val id: String, // Mã sinh viên, ví dụ "SV01"
    val tenSV: String, // Tên sinh viên, ví dụ "Nguyen Van A"
    val danhSachMuon: MutableList<Book> // Sinh viên "sở hữu" một danh sách Sách đã mượn
)