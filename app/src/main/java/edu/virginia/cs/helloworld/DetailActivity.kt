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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import edu.virginia.cs.helloworld.ui.theme.HelloWorldTheme
import edu.virginia.cs.helloworld.views.ItemDetail

class DetailActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            HelloWorldTheme {
                val viewModel:DetailViewModel by viewModels<DetailViewModel>()
                val detailUIState by viewModel.detailState.collectAsState()

                Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        ItemDetail(
                            name = detailUIState.name,
                            date = detailUIState.dueDate,
                            completed = detailUIState.completed,
                            completedDate = detailUIState.completedDate,
                            onNameSave = { newName -> viewModel.rename(newName) },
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