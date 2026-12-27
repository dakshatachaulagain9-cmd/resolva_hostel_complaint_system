package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.ui.theme.*

@Composable
fun ProfileScreen(
    onDashboard: () -> Unit,
    onMyComplaints: () -> Unit,
    onLogout: () -> Unit
) {
    var name by remember { mutableStateOf("Ram") }
    var phone by remember { mutableStateOf("") }
    var block by remember { mutableStateOf("") }
    var room by remember { mutableStateOf("") }
    var showEdit by remember { mutableStateOf(false) }
    val email = "ram@test.com"
    val card = RoundedCornerShape(20.dp)

    if (showEdit) {
        var n by remember { mutableStateOf(name) }
        var p by remember { mutableStateOf(phone) }
        var b by remember { mutableStateOf(block) }
        var r by remember { mutableStateOf(room) }
        AlertDialog(
            onDismissRequest = { showEdit = false },
            containerColor = CardBg,
            title = { Text("Edit details", color = Ink) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(n, { n = it }, label = { Text("Name") },
                        singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(p, { p = it }, label = { Text("Phone") },
                        singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(b, { b = it }, label = { Text("Block") },
                        singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(r, { r = it }, label = { Text("Room number") },
                        singleLine = true, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (n.isNotBlank()) {
                        name = n.trim(); phone = p.trim(); block = b.trim(); room = r.trim()
                        showEdit = false
                    }
                }) { Text("Save", color = Indigo) }
            },
            dismissButton = {
                TextButton(onClick = { showEdit = false }) { Text("Cancel", color = Muted) }
            }
        )
    }

    Column(Modifier.fillMaxSize().background(Bg)) {


        Row(
            Modifier.fillMaxWidth().background(Indigo).padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Resolva", color = OnMint, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onDashboard) {
                    Text("Dashboard", color = OnMint, fontSize = 13.sp)
                }
                TextButton(onClick = onMyComplaints) {
                    Text("Complaints", color = OnMint, fontSize = 13.sp)
                }
                Box(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(OnMint)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) { Text("Profile", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                TextButton(onClick = onLogout) {
                    Text("Log out", color = OnMint, fontSize = 13.sp)
                }
            }
        }

        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Your profile", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.Bold)


            Column(
                Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                    .background(CardBg).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Profile picture", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("JPG, PNG or WebP, up to 2 MB.", color = Muted, fontSize = 14.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(84.dp).clip(CircleShape).background(Forest),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            name.take(1).uppercase(), color = Indigo,
                            fontSize = 36.sp, fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Button(
                        onClick = { /* choose file later */ },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = Ink)
                    ) { Text("Choose file") }
                }
                Button(
                    onClick = { /* upload later */ },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Forest, contentColor = Muted)
                ) { Text("Upload picture") }
            }


            Column(
                Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                    .background(CardBg).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Details", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    OutlinedButton(onClick = { showEdit = true }, shape = RoundedCornerShape(12.dp)) {
                        Text("Edit", color = Ink)
                    }
                }
                DetailRow("Name", name)
                DetailRow("Email", email)
                DetailRow("Phone", phone.ifBlank { "Not added" })
                DetailRow("Block", block.ifBlank { "Not added" })
                DetailRow("Room number", room.ifBlank { "Not added" })
                DetailRow("Role", "hosteller")
                DetailRow("Member since", "12/15/2026")
            }
        }

        HorizontalDivider(color = Line)
        Column(Modifier.fillMaxWidth().background(NavBg).padding(16.dp)) {
            Text("Resolva, a Hostel Complaint and Maintenance System", color = Muted, fontSize = 12.sp)
            Text("© 2026 All rights reserved", color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(label, color = Muted, fontSize = 14.sp, modifier = Modifier.width(110.dp))
        Text(value, color = Ink, fontSize = 14.sp)
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 800)
@Composable
fun ProfilePreview() {
    ResolvaTheme { ProfileScreen(onDashboard = {}, onMyComplaints = {}, onLogout = {}) }
}