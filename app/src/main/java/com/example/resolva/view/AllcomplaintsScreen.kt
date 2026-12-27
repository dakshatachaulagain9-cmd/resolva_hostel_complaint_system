package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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

private val statusOptions = listOf("pending", "in_progress", "resolved")

private fun statusLabel(s: String) = when (s) {
    "pending" -> "Pending"
    "in_progress" -> "In progress"
    "resolved" -> "Resolved"
    else -> "All status"
}

@Composable
fun AdminComplaintsScreen(onBack: () -> Unit, onLogout: () -> Unit = {}) {
    val complaints = remember { mutableStateListOf<Complaint>().apply { addAll(sampleComplaints) } }
    var search by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("all") }
    var filterOpen by remember { mutableStateOf(false) }
    var toDelete by remember { mutableStateOf<Complaint?>(null) }
    val card = RoundedCornerShape(20.dp)

    val shown = complaints.filter {
        (filter == "all" || it.status == filter) &&
                (search.isBlank() || it.title.contains(search, true))
    }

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

    Column(Modifier.fillMaxSize().background(Bg)) {


        Column(Modifier.fillMaxWidth().background(Indigo).padding(12.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Resolva", color = OnMint, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = onLogout) {
                    Text("Log out", color = OnMint, fontWeight = FontWeight.SemiBold)
                }
            }
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text("Admin dashboard", color = OnMint, fontSize = 13.sp)
                }
                Box(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(OnMint)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) { Text("All complaints", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                TextButton(onClick = { /* hostellers page later */ }) {
                    Text("Hostellers", color = OnMint, fontSize = 13.sp)
                }
            }
        }

        LazyColumn(
            Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("All complaints", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
            item {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Search by title", color = Muted) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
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
            item {

                Box {
                    OutlinedButton(
                        onClick = { filterOpen = true },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Text(
                            if (filter == "all") "All status" else statusLabel(filter),
                            color = Ink, modifier = Modifier.weight(1f)
                        )
                        Text("▾", color = Muted)
                    }
                    DropdownMenu(expanded = filterOpen, onDismissRequest = { filterOpen = false }) {
                        DropdownMenuItem(
                            text = { Text("All status") },
                            onClick = { filter = "all"; filterOpen = false }
                        )
                        statusOptions.forEach { s ->
                            DropdownMenuItem(
                                text = { Text(statusLabel(s)) },
                                onClick = { filter = s; filterOpen = false }
                            )
                        }
                    }
                }
            }
            if (shown.isEmpty()) item { Text("No complaints found.", color = Ink) }
            items(shown, key = { it.id }) { c ->
                var open by remember { mutableStateOf(false) }
                Column(
                    Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                        .background(CardBg).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(c.title, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                    Text("Hosteller: ${hostellerName(c.hostellerId)}  •  ${c.category}",
                        color = Muted, fontSize = 13.sp)
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box {
                            OutlinedButton(onClick = { open = true }, shape = RoundedCornerShape(12.dp)) {
                                Text(statusLabel(c.status), color = Ink)
                                Spacer(Modifier.width(6.dp))
                                Text("▾", color = Muted)
                            }
                            DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                                statusOptions.forEach { s ->
                                    DropdownMenuItem(
                                        text = { Text(statusLabel(s)) },
                                        onClick = {
                                            val i = complaints.indexOfFirst { it.id == c.id }
                                            if (i >= 0) complaints[i] = c.copy(status = s)
                                            open = false
                                        }
                                    )
                                }
                            }
                        }
                        OutlinedButton(
                            onClick = { toDelete = c },
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Delete", color = RoseText) }
                    }
                }
            }
        }
    }
}


private fun hostellerName(id: String) = when (id) {
    "1" -> "ram"
    "2" -> "gita"
    else -> "sita"
}

@Preview(showBackground = true, widthDp = 390, heightDp = 900)
@Composable
fun AdminComplaintsPreview() {
    ResolvaTheme { AdminComplaintsScreen(onBack = {}) }
}