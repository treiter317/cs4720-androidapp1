package edu.virginia.cs.helloworld

import androidx.lifecycle.ViewModel
import edu.virginia.cs.helloworld.model.BucketItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Date

data class MainUIState(
    val bucketList: List<BucketItem> = listOf()
)

class MainViewModel: ViewModel() {

    private val _bucketListState = MutableStateFlow(MainUIState())
    val bucketListState: StateFlow<MainUIState> = _bucketListState.asStateFlow()

    private val size get() = _bucketListState.value.bucketList.size

    fun toggleCompletion(bucketItem: BucketItem) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList.map { item ->
                    if (item.id == bucketItem.id) {
                        item.copy(
                            completed = !item.completed,
                            completedDate = if (!item.completed) Date() else null
                        )
                    } else item
                }
            )
        }
        orderBucketListState()
    }

    fun addBucketItem(newName: String, date: Date) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList + BucketItem(name = newName, dueDate = date, id = size + 1)
            )
        }
        orderBucketListState()
    }

    fun deleteBucketItem(index: Int) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList.filterIndexed { ind, _ ->
                    ind != index
                }
            )
        }
        orderBucketListState()
    }

    fun updateBucketItem(id: Int, newName: String, newDueDate: Date, newCompleted: Boolean, newCompletedDate: Date?) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList.map { item ->
                    if (item.id == id) {
                        item.copy(
                            name = newName,
                            dueDate = newDueDate,
                            completed = newCompleted,
                            completedDate = when {
                                newCompleted && item.completedDate == null -> Date() // Set completion date only if it was not completed before
                                newCompleted -> newCompletedDate // Keep existing completedDate if already completed
                                else -> null // Reset completedDate if marking incomplete
                            }
                        )
                    } else item
                }
            )
        }
        orderBucketListState()
    }

    //created this function with help from ChatGPT
    private fun orderBucketListState() {
        _bucketListState.update { currentState ->
            currentState.copy(bucketList = currentState.bucketList.sortedWith(
                compareByDescending<BucketItem> { it.completed }
                    .thenBy { it.dueDate }
            ))
        }
    }


}