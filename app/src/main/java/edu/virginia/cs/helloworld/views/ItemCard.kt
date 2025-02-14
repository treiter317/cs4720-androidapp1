package edu.virginia.cs.helloworld.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import edu.virginia.cs.helloworld.MainViewModel
import edu.virginia.cs.helloworld.model.BucketItem
import edu.virginia.cs.helloworld.ui.theme.HelloWorldTheme
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ItemCard(
    bucketItem: BucketItem,
    viewModel: MainViewModel,
    onDeleteClick: () -> Unit = {},
    onDetail: () -> Unit = {},
) {

    val dateFormatter = remember { SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()) }
    val formattedDueDate = dateFormatter.format(bucketItem.dueDate)

    HelloWorldTheme {
        Surface(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.primary
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Row (
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(text = bucketItem.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(text = "Due: $formattedDueDate",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White
                        )
                    }
                    IconButton(
                        onClick = onDetail
                    ) {
                        Image(Icons.Filled.Edit, contentDescription = "Edit Task")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = bucketItem.completed,
                        onCheckedChange = { viewModel.toggleCompletion(bucketItem)},
                        colors = CheckboxDefaults.colors(
                            checkedColor = MaterialTheme.colorScheme.tertiary,
                            uncheckedColor = MaterialTheme.colorScheme.tertiary,
                            checkmarkColor = Color.Black
                        )
                    )
                    Text(
                        text = if (bucketItem.completed) {
                            "Completed: ${bucketItem.completedDate?.let { dateFormatter.format(it) } ?: "N/A"}"
                        } else {
                            "Incomplete"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                   modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End

                ) {
                    Button(
                        modifier = Modifier.weight(0.25f),
                        onClick = onDeleteClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary,
                        )
                    ) {
                        Image(Icons.Filled.Delete, contentDescription = "Delete Task")
                    }
                }
            }
        }
    }
}
//
//
//@Preview(showBackground = true)
//@Composable
//fun CounterCardPreview() {
//    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
//    val dueDate: Date = dateFormat.parse("2025-05-01")!!
//
//    ItemCard(BucketItem("Finish this assignment", dueDate))
//}