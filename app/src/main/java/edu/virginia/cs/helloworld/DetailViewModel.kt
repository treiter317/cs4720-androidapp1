package edu.virginia.cs.helloworld

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.virginia.cs.helloworld.model.BucketItem
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date


class DetailViewModel (
    private val itemId: Int,
    private val mainViewModel: MainViewModel,
) : ViewModel() {
    private val _detailState = MutableStateFlow(BucketItem("", Date()))
    val detailState = _detailState.asStateFlow()

    init {
        viewModelScope.launch(IO) {
            println("Item length in view model: " + mainViewModel.bucketListState.value.bucketList.size)
            val bucketItem = mainViewModel.bucketListState.value.bucketList.find { it.id == itemId }
            println(bucketItem?.name)
            bucketItem?.let { _detailState.value = it }
        }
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
