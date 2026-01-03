package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(todo: Todo, onBack: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {

        Text(text = "Nama: Vivi Permata Sari")
        Text(text = "NIM: 2702237114")

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Title:")
        Text(text = todo.title)

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Status:")
        Text(text = if (todo.completed) "Completed" else "Not Completed")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onBack) {
            Text("Back")
        }
    }
}
