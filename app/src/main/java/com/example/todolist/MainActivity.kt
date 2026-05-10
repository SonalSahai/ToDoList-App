package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Task(
    val title: String,
    var isCompleted: MutableState<Boolean> = mutableStateOf(false)
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TodoApp()
        }
    }
}

@Composable
fun TodoApp() {

    var task by remember {
        mutableStateOf("")
    }

    val taskList = remember {
        mutableStateListOf<Task>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "To-Do App",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = task,
                onValueChange = {
                    task = it
                },
                modifier = Modifier.weight(1f),
                label = {
                    Text("Enter Task")
                }
            )

            Spacer(modifier = Modifier.width(10.dp))

            Button(
                onClick = {

                    if (task.isNotEmpty()) {
                        taskList.add(Task(task))
                        task = ""
                    }
                }
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(taskList) { currentTask ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(15.dp),

                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {

                            Checkbox(
                                checked = currentTask.isCompleted.value,
                                onCheckedChange = {
                                    currentTask.isCompleted.value = it
                                }
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = currentTask.title,
                                fontSize = 20.sp
                            )
                        }

                        Button(
                            onClick = {
                                taskList.remove(currentTask)
                            }
                        ) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}