package com.example.bmiapp.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmiapp.viewmodel.BmiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: BmiViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "BMI Calculator") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = viewModel.weight,
                onValueChange = { viewModel.weight = it.filter { c -> c.isDigit() || c == '.' } },
                label = { Text("Cân nặng (kg)") },
                modifier = Modifier.fillMaxWidth()
            )


            Spacer(modifier = Modifier.height(12.dp))


            OutlinedTextField(
                value = viewModel.height,
                onValueChange = { viewModel.height = it.filter { c -> c.isDigit() || c == '.' } },
                label = { Text("Chiều cao (cm)") },
                modifier = Modifier.fillMaxWidth()
            )


            Spacer(modifier = Modifier.height(18.dp))


            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(modifier = Modifier.weight(1f), onClick = { viewModel.calculateBmi() }) {
                    Text("Tính BMI")
                }


                OutlinedButton(modifier = Modifier.weight(1f), onClick = { viewModel.reset() }) {
                    Text("Xóa")
                }
            }


            Spacer(modifier = Modifier.height(24.dp))


            if (viewModel.error.isNotEmpty()) {
                Text(text = viewModel.error, color = MaterialTheme.colorScheme.error)
            }


            if (viewModel.bmiResult.isNotEmpty()) {
                Text(text = "BMI: ${viewModel.bmiResult}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Phân loại: ${viewModel.category}", fontSize = 18.sp)
            }
        }
    }
}