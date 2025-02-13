package edu.virginia.cs.helloworld

import androidx.lifecycle.ViewModel
import edu.virginia.cs.helloworld.model.BucketItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Date

data class MainUIState(
    val bucketList: List<BucketItem> = listOf(BucketItem("Test", Date()))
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
    }

    fun addBucketItem(newName: String, date: Date) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList + BucketItem(name = newName, dueDate = date, id = size + 1)
            )
        }
    }

    fun deleteBucketItem(index: Int) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList.filterIndexed { ind, _ ->
                    ind != index
                }
            )
        }
    }
}