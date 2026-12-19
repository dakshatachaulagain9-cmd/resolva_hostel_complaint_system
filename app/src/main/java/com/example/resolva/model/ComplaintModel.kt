package com.example.resolva.model

data class Complaint(
    var id: String = "",
    var hostellerId: String = "",
    var title: String = "",
    var category: String = "",
    var room: String = "",
    var description: String = "",
    var status: String = "pending",
    var createdAt: Long = 0L
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "id" to id,
            "hostellerId" to hostellerId,
            "title" to title,
            "category" to category,
            "room" to room,
            "description" to description,
            "status" to status,
            "createdAt" to createdAt
        )
    }
}