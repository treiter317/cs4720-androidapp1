package edu.virginia.cs.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import edu.virginia.cs.helloworld.ui.theme.HelloWorldTheme
import edu.virginia.cs.helloworld.views.ItemDetail

class DetailActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val itemID = intent.getIntExtra("id", -1)
        println("DetailActivity:, Received ID: $itemID")

        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel by viewModels()

            @Suppress("UNCHECKED_CAST")
            val detailViewModel by viewModels<DetailViewModel> {
                object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return DetailViewModel(itemID, mainViewModel) as T
                    }
                }
            }

            HelloWorldTheme {
                val bucketItem by detailViewModel.detailState.collectAsState()
                Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        ItemDetail(
                            name = bucketItem.name,
                            date = bucketItem.dueDate,
                            completed = bucketItem.completed,
                            completedDate = bucketItem.completedDate,
                            onNameSave = { newName -> detailViewModel.rename(newName) },
                            onFinish = {
                                setResult(RESULT_OK)
                                finish()
                            }
                        )
                    }
                }
            }
        }
    }
}