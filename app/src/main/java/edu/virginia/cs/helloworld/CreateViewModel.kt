package edu.virginia.cs.helloworld

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Date

class CreateViewModel: ViewModel() {

    private val _taskName = MutableStateFlow("")
    val taskName: StateFlow<String> = _taskName

    private val _dueDate = MutableStateFlow<Date>(Date())
    val dueDate: StateFlow<Date> = _dueDate

    fun updateTaskName(newName: String) {
        _taskName.value = newName
    }

    fun updateDueDate(newDate: Date) {
        _dueDate.value = newDate
    }
}