package edu.virginia.cs.helloworld

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.virginia.cs.helloworld.ui.theme.HelloWorldTheme
import edu.virginia.cs.helloworld.views.ItemCard
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel:MainViewModel by viewModels<MainViewModel>()

        enableEdgeToEdge()
        setContent {
            HelloWorldTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        MainActivityScreen(viewModel)
                    }
                }
            }
        }
    }
}

@Composable
private fun MainActivityScreen(
    viewModel: MainViewModel
) {
    val bucketItems by viewModel.bucketListState.collectAsState()
    val context = LocalContext.current

    val detailLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val id = result.data?.getIntExtra("id", -1)
            val name = result.data?.getStringExtra("name")
            val dueDate = result.data?.getLongExtra("dueDate", -1L)
            val completed = result.data?.getBooleanExtra("completed", false)
            val completedDate = result.data?.getLongExtra("completedDate", -1L)

            if (id != null && name != null && name != "" && dueDate != null && dueDate != -1L && completed != null) {
                viewModel.updateBucketItem(id, name, Date(dueDate), completed,
                    completedDate?.let { Date(it) })
            }
        }
    }

    val createLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val name = result.data?.getStringExtra("name")
            val dueDate = result.data?.getLongExtra("dueDate", -1L)

            if (name != null && name != "" && dueDate != null && dueDate != -1L) {
                viewModel.addBucketItem(name, Date(dueDate))
            }
        }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),

            ) {
            Text(
                text = "Welcome to Your Personal Bucket List!",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
        LazyColumn(modifier = Modifier.weight(1f)) {
            itemsIndexed(bucketItems.bucketList) { index, bucketItem ->
                ItemCard(
                    bucketItem = bucketItem,
                    onDeleteClick = { viewModel.deleteBucketItem(index) },
                    viewModel = viewModel,
                    onDetail = {
                        val detailIntent = Intent(
                            context,
                            DetailActivity::class.java
                        ).apply {
                            // I saw online that you can make an object @parcelize (can be passed through) but couldn't figure it out easily
                            putExtra("id", bucketItem.id)
                            putExtra("name", bucketItem.name)
                            putExtra("dueDate", bucketItem.dueDate.time)
                            putExtra("completed", bucketItem.completed)
                            putExtra("completedDate", bucketItem.completedDate?.time)
                        }
                        detailLauncher.launch(detailIntent)
                    }
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(onClick = {
                val createIntent = Intent(
                    context,
                    CreateActivity::class.java
                )
                createLauncher.launch(createIntent)
            }) {
                Icon(
                    Icons.TwoTone.Add,
                    contentDescription = "add bucket list item",
                    tint = Color.White,
                    modifier = Modifier.size(120.dp)
                        .background(MaterialTheme.colorScheme.secondary)
                        .clip(CircleShape)

                )
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HelloWorldTheme {
        Greeting("Android")
    }
}