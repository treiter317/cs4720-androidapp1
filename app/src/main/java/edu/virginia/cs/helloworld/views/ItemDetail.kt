package edu.virginia.cs.helloworld.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import java.util.Date

@Composable
fun ItemDetail(
    name: String,
    date: Date,
    completed: Boolean,
    completedDate: Date?,
    onNameSave: (String) -> Unit = {},
    onCompleteToggle: () -> Unit = {},
    onFinish: () -> Unit = {}
) {
    var nameEntry by rememberSaveable { mutableStateOf(name) }
    var dateEntry by rememberSaveable { mutableStateOf(date) }
    var completedCheckbox by rememberSaveable { mutableStateOf(completed) }
    var savedRecently by rememberSaveable { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Current Bucket List Item: $name")

        OutlinedTextField(
            value = nameEntry,
            onValueChange = {
                newEntry -> nameEntry = newEntry
                savedRecently = false
            },
            label = { Text("Bucket List Item") }
        )
        Row {
            TextButton(
                modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer),
                onClick = {
                    onNameSave(nameEntry)
                    savedRecently = true
                },

            ) {
                Text("Save")
            }
            if (savedRecently) { Text("just saved!") }
        }
        TextButton(
            modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer),
            onClick = onFinish
        ) {
            Text("Back")
        }
    }
}