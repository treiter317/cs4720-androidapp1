package edu.virginia.cs.helloworld

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.virginia.cs.helloworld.model.BucketItem
import edu.virginia.cs.helloworld.ui.theme.HelloWorldTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DetailActivity : ComponentActivity() {

    private val detailViewModel:DetailViewModel by viewModels<DetailViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val itemID = intent.getIntExtra("id", -1)
        val name = intent.getStringExtra("name") ?: ""
        val dueDateMillis = intent.getLongExtra("dueDate", -1L)
        val completed = intent.getBooleanExtra("completed", false)
        val completedDateMillis = intent.getLongExtra("completedDate", -1L)

        // converting back to Date objects
        val dueDate = if (dueDateMillis != -1L) Date(dueDateMillis) else Date()
        val completedDate = if (completedDateMillis != -1L) Date(completedDateMillis) else null

        detailViewModel.loadBucketData(itemID, name, dueDate, completed, completedDate)

        enableEdgeToEdge()
        setContent {

            HelloWorldTheme {
                val bucketItem by detailViewModel.detailState.collectAsState()
                Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        ItemDetail(
                            // if more time: this should be refactored to pass through just BucketItem and viewModel instead
                            bucketItem = bucketItem,
//                            id = bucketItem.id,
//                            name = bucketItem.name,
//                            dueDate = bucketItem.dueDate,
//                            completed = bucketItem.completed,
//                            completedDate = bucketItem.completedDate,
                            onNameChange = { newName:String -> detailViewModel.rename(newName) },
                            onDueDateChange = { newDueDate:Date -> detailViewModel.changeDueDate(newDueDate)},
                            onCompleteToggle = { detailViewModel.toggleCompleted() },
                            onFinish = { bucketItem ->
                                val result = Intent().apply {
                                    putExtra("id", bucketItem.id)
                                    putExtra("name", bucketItem.name)
                                    putExtra("dueDate", bucketItem.dueDate.time)
                                    putExtra("completed", bucketItem.completed)
                                    putExtra("completedDate", bucketItem.completedDate?.time)
                                }
                                setResult(RESULT_OK, result)
                                finish()
                            },
                            onBack = {
                                setResult(RESULT_CANCELED)
                                finish()
                            }
                        )
                    }
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun ItemDetail(
//        id: Int,
//        name: String,
//        dueDate: Date,
//        completed: Boolean,
//        completedDate: Date?,
        bucketItem: BucketItem,
        onNameChange: (String) -> Unit = {},
        onDueDateChange: (Date) -> Unit = {},
        onCompleteToggle: () -> Unit = {},
        onFinish: (BucketItem) -> Unit,
        onBack: () -> Unit = {}
    ) {

        val dateFormatter = remember { SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()) }
        val originalName by remember { mutableStateOf(bucketItem.name) }

            Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Current Bucket List Item: $originalName")

            OutlinedTextField(
                value = bucketItem.name,
                onValueChange = { newName -> onNameChange(newName) },
                label = { Text("Bucket List Item") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = bucketItem.dueDate.time - 86_400_000L
            )
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
            LaunchedEffect(datePickerState.selectedDateMillis) {
                datePickerState.selectedDateMillis?.let { millis ->
                    // For some reason (likely time zone issue) the recorded date is one day behind the selected date
                    val correctedMillis = millis + 86_400_000L
                    onDueDateChange(Date(correctedMillis))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Checkbox(
                    checked = bucketItem.completed,
                    onCheckedChange = { onCompleteToggle() }
                )
                Text(
                    text = if (bucketItem.completed) {
                        "Completed: ${bucketItem.completedDate?.let { dateFormatter.format(it) } ?: "N/A"}"
                    } else {
                        "Incomplete"
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Row {
                TextButton(
                    modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer),
                    onClick = {onFinish(bucketItem)},
                    ) {
                    Text("Save")
                }
            }
            TextButton(
                modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer),
                onClick = onBack
            ) {
                Text("Back")
            }
        }
    }
}