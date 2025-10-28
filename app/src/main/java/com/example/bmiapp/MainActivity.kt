package com.example.bmiapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.bmiapp.ui.theme.MainScreen
import com.example.bmiapp.ui.theme.BMIAppTheme
import com.example.bmiapp.viewmodel.BmiViewModel


class MainActivity : ComponentActivity() {
    private val viewModel: BmiViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BMIAppTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}