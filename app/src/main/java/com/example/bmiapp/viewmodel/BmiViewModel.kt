package com.example.bmiapp.viewmodel
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class BmiViewModel : ViewModel() {


    var weight by mutableStateOf("") // kg
    var height by mutableStateOf("") // cm


    var bmiResult by mutableStateOf("")
    var category by mutableStateOf("")
    var error by mutableStateOf("")


    fun calculateBmi() {
        error = ""
        bmiResult = ""
        category = ""


        val w = weight.toFloatOrNull()
        val hCm = height.toFloatOrNull()


        if (w == null || hCm == null) {
            error = "Vui lòng nhập số hợp lệ"
            return
        }


        if (w <= 0f || hCm <= 0f) {
            error = "Giá trị phải lớn hơn 0"
            return
        }


        val h = hCm / 100f // convert to meters
        val bmi = w / (h * h)
        bmiResult = String.format("%.2f", bmi)
        category = when {
            bmi < 18.5f -> "Gầy"
            bmi < 25f -> "Bình thường"
            bmi < 30f -> "Thừa cân"
            else -> "Béo phì"
        }
    }


    fun reset() {
        weight = ""
        height = ""
        bmiResult = ""
        category = ""
        error = ""
    }
}