package edu.virginia.cs.helloworld

import androidx.lifecycle.ViewModel
import edu.virginia.cs.helloworld.model.BucketItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Date


data class DetailUIState(
    val name: String,
    val dueDate: Date,
    val completed: Boolean = false,
    val completedDate: Date? = null
)

class DetailViewModel : ViewModel() {

    private val _detailState = MutableStateFlow(DetailUIState("", Date()))
    val detailState = _detailState.asStateFlow()

    fun loadBucketItem(item: BucketItem) {
        _detailState.value = DetailUIState(
            name = item.name,
            dueDate = item.dueDate,
            completed = item.completed,
            completedDate = item.completedDate
        )
    }

    fun markCompleted() {
        _detailState.update { currentState ->
            currentState.copy(completed = true, completedDate = Date())
        }
    }

    fun markIncomplete() {
        _detailState.update { currentState ->
            currentState.copy(completed = false, completedDate = null)
        }
    }

    fun rename(newName: String) {
        _detailState.update { currentState ->
            currentState.copy(name = newName)
        }
    }
}
