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

    val size get() = _bucketListState.value.bucketList.size

    fun addBucketItem(newName: String, date: Date) {
        _bucketListState.update { currentState ->
            currentState.copy(
                bucketList = currentState.bucketList + BucketItem(name = newName, dueDate = date)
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