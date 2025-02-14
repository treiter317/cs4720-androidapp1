package edu.virginia.cs.helloworld

import androidx.lifecycle.ViewModel
import edu.virginia.cs.helloworld.model.BucketItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Date


class DetailViewModel () : ViewModel() {
    private val _detailState = MutableStateFlow(BucketItem("", Date()))
    val detailState = _detailState.asStateFlow()

    fun loadBucketData(id: Int, name: String, dueDate: Date, completed: Boolean, completedDate: Date?) {
        _detailState.value = BucketItem(name, dueDate, completed, completedDate, id)
    }

    fun toggleCompleted() {
        _detailState.update { currentState ->
            currentState.copy(completed = !currentState.completed, completedDate = if (!currentState.completed) Date() else null)
        }
    }

    fun rename(newName: String) {
        _detailState.update { currentState ->
            currentState.copy(name = newName)
        }
    }

    fun changeDueDate(newDate: Date) {
        _detailState.update { currentState ->
            currentState.copy(dueDate = newDate)
        }
    }
}
