package com.example.bai_tap_tuan04.thuvien

data class Book(
    val id: String, // Mã sách, ví dụ "S01"
    val tenSach: String, // Tên sách, ví dụ "Sách 01"
    var daMuon: Boolean = false // Trạng thái sách
)