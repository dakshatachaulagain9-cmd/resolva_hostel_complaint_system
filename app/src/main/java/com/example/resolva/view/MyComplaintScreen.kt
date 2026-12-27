package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.model.Complaint
import com.example.resolva.ui.theme.*

@Composable
fun MyComplaintsScreen(onBack: () -> Unit, onReport: () -> Unit) {
    val complaints = remember {
        mutableStateListOf<Complaint>().apply {
            addAll(sampleComplaints.filter { it.hostellerId == "1" })
        }
    }
    var search by remember { mutableStateOf("") }
    var toDelete by remember { mutableStateOf<Complaint?>(null) }
    var toEdit by remember { mutableStateOf<Complaint?>(null) }

    val shown = complaints.filter { search.isBlank() || it.title.contains(search, true) }

    toDelete?.let { c ->
        AlertDialog(
            onDismissRequest = { toDelete = null },
            containerColor = CardBg,
            title = { Text("Delete complaint?", color = Ink) },
            text = { Text("\"${c.title}\" will be removed.", color = Muted) },
            confirmButton = {
                TextButton(onClick = {
                    complaints.removeAll { it.id == c.id }
                    toDelete = null
                }) { Text("Delete", color = RoseText) }
            },
            dismissButton = {
                TextButton(onClick = { toDelete = null }) { Text("Cancel", color = Indigo) }
            }
        )
    }

    toEdit?.let { c ->
        var title by remember(c.id) { mutableStateOf(c.title) }
        var description by remember(c.id) { mutableStateOf(c.description) }
        AlertDialog(
            onDismissRequest = { toEdit = null },
            containerColor = CardBg,
            title = { Text("Edit complaint", color = Ink) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        title, { title = it }, label = { Text("Title") },
                        singleLine = true, modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        description, { description = it }, label = { Text("Description") },
                        minLines = 3, modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val i = complaints.indexOfFirst { it.id == c.id }
                    if (i >= 0 && title.isNotBlank() && description.length >= 10) {
                        complaints[i] = c.copy(title = title.trim(), description = description.trim())
                        toEdit = null
                    }
                }) { Text("Save", color = Indigo) }
            },
            dismissButton = {
                TextButton(onClick = { toEdit = null }) { Text("Cancel", color = Muted) }
            }
        )
    }

    Column(Modifier.fillMaxSize().background(Bg)) {


        Row(
            Modifier.fillMaxWidth().background(Indigo).padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Resolva", color = OnMint, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onBack) {
                    Text("Dashboard", color = OnMint, fontWeight = FontWeight.SemiBold)
                }
                Box(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(OnMint)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("My Complaints", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        LazyColumn(
            Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Complaints", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text("${shown.size} shown", color = Muted, fontSize = 14.sp)
                    }
                    Button(onClick = onReport, shape = RoundedCornerShape(12.dp)) {
                        Text("New complaint", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Search by title", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = { Text("Type a title", color = Muted) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Indigo,
                            unfocusedBorderColor = Line,
                            focusedTextColor = Ink,
                            unfocusedTextColor = Ink,
                            cursorColor = Indigo
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            if (shown.isEmpty()) item { Text("No complaints found.", color = Ink, fontSize = 16.sp) }
            items(shown, key = { it.id }) { c ->
                ComplaintCard(c, showActions = c.status == "pending") {
                    OutlinedButton(onClick = { toEdit = c }, shape = RoundedCornerShape(12.dp)) {
                        Text("Edit", color = Indigo)
                    }
                    OutlinedButton(onClick = { toDelete = c }, shape = RoundedCornerShape(12.dp)) {
                        Text("Delete", color = RoseText)
                    }
                }
            }
        }


        HorizontalDivider(color = Line)
        Column(Modifier.fillMaxWidth().background(NavBg).padding(16.dp)) {
            Text("Resolva, a Hostel Complaint and Maintenance System", color = Muted, fontSize = 12.sp)
            Text("© 2026 All rights reserved", color = Muted, fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 800)
@Composable
fun MyComplaintsPreview() {
    ResolvaTheme { MyComplaintsScreen(onBack = {}, onReport = {}) }
}