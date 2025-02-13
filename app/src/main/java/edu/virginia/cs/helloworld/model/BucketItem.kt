package edu.virginia.cs.helloworld.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

data class BucketItem(
    val name: String,
    val dueDate: Date,
    val completed: Boolean = false,
    val completedDate: Date? = null,
    val id: Int = 0,
) {
    fun markCompleted(completedDate: Date = Date()): BucketItem {
        return this.copy(completed = true, completedDate = completedDate)
    }

    fun markIncomplete(): BucketItem {
        return this.copy(completed = false, completedDate = null)
    }
}


