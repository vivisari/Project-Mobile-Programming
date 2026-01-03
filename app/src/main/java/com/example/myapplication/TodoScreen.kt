package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun TodoScreen() {
    val scope = rememberCoroutineScope()
    var todos by remember { mutableStateOf<List<Todo>>(emptyList()) }
    var selectedTodo by remember { mutableStateOf<Todo?>(null) }

    LaunchedEffect(Unit) {
        todos = ApiService.create().getTodos()
    }

    if (selectedTodo == null) {
        LazyColumn {
            items(todos) { todo ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { selectedTodo = todo }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = todo.title)
                        Text(
                            text = if (todo.completed) "Completed" else "Not Completed",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    } else {
        DetailScreen(todo = selectedTodo!!) {
            selectedTodo = null
        }
    }
}
