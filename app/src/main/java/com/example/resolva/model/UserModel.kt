package com.example.resolva.model

data class User(
    var id: String = "",
    var name: String = "",
    var email: String = "",
    var password: String = "",
    var role: String = "hosteller",
    var createdAt: Long = 0L
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "id" to id,
            "name" to name,
            "email" to email,
            "role" to role,
            "createdAt" to createdAt
        )
    }
}