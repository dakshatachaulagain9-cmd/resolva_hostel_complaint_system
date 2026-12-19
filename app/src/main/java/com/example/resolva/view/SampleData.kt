package com.example.resolva.view

import com.example.resolva.model.Complaint

val sampleComplaints = listOf(
    Complaint(id = "1", hostellerId = "1", title = "Tap leaking", category = "Plumbing",
        room = "A-204", description = "Water drips all night.", status = "in_progress"),
    Complaint(id = "2", hostellerId = "1", title = "Fan not working", category = "Electrical",
        room = "A-204", description = "Ceiling fan is stuck.", status = "pending"),
    Complaint(id = "3", hostellerId = "2", title = "Broken window", category = "Furniture",
        room = "B-110", description = "Glass is cracked.", status = "pending"),
    Complaint(id = "4", hostellerId = "3", title = "Wi-Fi is slow", category = "Internet",
        room = "C-305", description = "No signal on floor 3.", status = "resolved")
)