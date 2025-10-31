package com.example.bai_tap_tuan04.thuvien

object LibraryManager {

    val tatCaSach = listOf(
        Book(id = "S01", tenSach = "Sách 01"),
        Book(id = "S02", tenSach = "Sách 02"),
        Book(id = "S03", tenSach = "Sách 03"),
        Book(id = "S04", tenSach = "Sách 04")
    )

    val danhSachSV = mutableListOf(
        Student(
            id = "SV01",
            tenSV = "Nguyễn Văn A",
            danhSachMuon = mutableListOf(tatCaSach[0], tatCaSach[1]) // SV A mượn Sách 01, 02
        ),
        Student(
            id = "SV02",
            tenSV = "Nguyễn Thị B",
            danhSachMuon = mutableListOf(tatCaSach[0]) // SV B mượn Sách 01
        ),
        Student(
            id = "SV03",
            tenSV = "Nguyễn Văn C",
            danhSachMuon = mutableListOf()
        )
    )
}