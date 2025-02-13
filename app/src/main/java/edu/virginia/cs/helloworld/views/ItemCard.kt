package edu.virginia.cs.helloworld.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.virginia.cs.helloworld.MainViewModel
import edu.virginia.cs.helloworld.model.BucketItem
import java.text.SimpleDateFormat
import java.util.Date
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

    Surface(
        modifier = Modifier.padding(4.dp)
    ) {
        Column(
            Modifier.background(MaterialTheme.colorScheme.primaryContainer)
        ) {
            Row {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                ) {
                    Text(text = bucketItem.name, style = MaterialTheme.typography.titleMedium)
                    Text(text = "Due: ${formattedDueDate}", style = MaterialTheme.typography.titleLarge)
                }
                IconButton(
                    onClick = onDetail
                ) {
                    Image(Icons.Filled.Edit, contentDescription = null)
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Checkbox(
                    checked = bucketItem.completed,
                    onCheckedChange = { viewModel.toggleCompletion(bucketItem) }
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
            Row(
               modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    modifier = Modifier.weight(0.25f),
                    onClick = onDeleteClick
                ) {
                    Image(Icons.Filled.Delete, contentDescription = null)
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