package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.ui.theme.*
import androidx.compose.ui.tooling.preview.Preview
@Composable
fun HostellerDashboardScreen(onReport: () -> Unit, onLogout: () -> Unit) {
    val mine = sampleComplaints.filter { it.hostellerId == "1" }
    val card = RoundedCornerShape(20.dp)

    Column(Modifier.fillMaxSize().background(Bg)) {

        // Mint top bar
        Row(
            Modifier.fillMaxWidth().background(Indigo).padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Resolva", color = OnMint, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(OnMint)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) { Text("Dashboard", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                TextButton(onClick = onLogout) {
                    Text("Log out", color = OnMint, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column {
                Text("Welcome back, Ram", color = Ink, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Text("Role: hosteller", color = Muted, fontSize = 14.sp)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TopLineStat("Open complaints", mine.count { it.status != "resolved" }.toString(), Modifier.weight(1f))
                TopLineStat("Resolved so far", mine.count { it.status == "resolved" }.toString(), Modifier.weight(1f))
                TopLineStat("Total reported", mine.size.toString(), Modifier.weight(1f))
            }

            Column(
                Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                    .background(CardBg).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("My complaints", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                if (mine.isEmpty()) {
                    Text("You have not reported anything yet.", color = Muted)
                } else {
                    mine.forEach { c ->
                        ComplaintCard(c, showActions = c.status == "pending") {
                            OutlinedButton(onClick = { /* edit later */ }) { Text("Edit", color = Indigo) }
                            OutlinedButton(onClick = { /* delete later */ }) { Text("Delete", color = RoseText) }
                        }
                    }
                }
                Button(
                    onClick = onReport,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(48.dp)
                ) { Text("Report a new problem", fontWeight = FontWeight.SemiBold) }
            }
        }
    }
}

@Composable
private fun TopLineStat(label: String, value: String, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(16.dp)
    Column(modifier.clip(shape).border(1.dp, Line, shape).background(CardBg)) {
        Box(Modifier.fillMaxWidth().height(3.dp).background(Orange))
        Column(Modifier.padding(12.dp)) {
            Text(value, color = Ink, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Muted, fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 800)
@Composable
fun HostellerDashboardPreview() {
    ResolvaTheme {
        HostellerDashboardScreen(onReport = {}, onLogout = {})
    }
}