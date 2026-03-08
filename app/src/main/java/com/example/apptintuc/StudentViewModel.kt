package com.example.apptintuc

import androidx.lifecycle.ViewModel

class StudentViewModel: ViewModel() {
    fun checkCreateStudent(ma: String, ten: String, tuoi: Int, mk: String): String {
        if (ma.isEmpty()
            || ten.isEmpty() || tuoi.toString().isEmpty()
            || mk.isEmpty())
            return "vui long nhap day du thong tin"
        else if(tuoi < 18)
            return "Tuoi phai lon hon 18"
        else {
            var st = Student(ma,ten,tuoi,mk)
            return "Dang ky thanh cong \n." + "Thong tin cua ban la \n$st"
        }
    }
}