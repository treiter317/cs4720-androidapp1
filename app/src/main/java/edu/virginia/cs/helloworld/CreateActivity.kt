package edu.virginia.cs.helloworld

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class CreateActivity : ComponentActivity() {

    private val createViewModel:CreateViewModel by viewModels<CreateViewModel>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CreateActivityContent(
                createViewModel = createViewModel,
                onSave = { name, dueDate ->
                    val result = Intent().apply {
                        putExtra("name", name)
                        putExtra("dueDate", dueDate.time)
                    }
                    setResult(RESULT_OK, result)
                    finish()
                },
                onBack = {
                    finish()
                }
            )
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun CreateActivityContent(
        createViewModel: CreateViewModel,
        onSave: (String, Date) -> Unit,
        onBack: () -> Unit = {}
    ) {
        val taskName by createViewModel.taskName.collectAsState()
        val dueDate by createViewModel.dueDate.collectAsState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Create a New Bucket List Item!"
            )
            OutlinedTextField(
                value = taskName,
                onValueChange = { createViewModel.updateTaskName(it) },
                label = { Text("Task Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = dueDate.time - 86_400_000L
            )
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
            LaunchedEffect(datePickerState.selectedDateMillis) {
                datePickerState.selectedDateMillis?.let { millis ->
                    // For some reason (likely time zone issue) the recorded date is one day behind the selected date
                    val correctedMillis = millis + 86_400_000L
                    createViewModel.updateDueDate(Date(correctedMillis))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                TextButton(
                    modifier = Modifier.background(colorScheme.primaryContainer),
                    onClick = {
                        onSave(taskName, dueDate)
                    })
                {
                    Text("Create")
                }
            }
            TextButton(
                modifier = Modifier.background(colorScheme.primaryContainer),
                onClick = onBack
            ) {
                Text("Back")
            }
        }
    }

    private fun convertMillisToDate(millis: Long): String {
        val formatter = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())
        formatter.timeZone = TimeZone.getDefault()
        return formatter.format(Date(millis))
    }


}
