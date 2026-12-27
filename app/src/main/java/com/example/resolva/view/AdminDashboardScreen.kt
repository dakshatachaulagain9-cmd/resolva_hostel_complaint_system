package com.example.resolva.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resolva.ui.theme.*

@Composable
fun AdminDashboardScreen(onAllComplaints: () -> Unit, onLogout: () -> Unit) {
    val all = sampleComplaints
    val recent = all.take(5)
    val byCategory = all.groupBy { it.category }.map { it.key to it.value.size }
        .sortedByDescending { it.second }
    val maxCount = (byCategory.maxOfOrNull { it.second } ?: 1).toFloat()
    val card = RoundedCornerShape(20.dp)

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
                Box(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(OnMint)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) { Text("Admin dashboard", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                TextButton(onClick = onAllComplaints) {
                    Text("All complaints", color = OnMint, fontSize = 13.sp)
                }
                TextButton(onClick = { /* hostellers page later */ }) {
                    Text("Hostellers", color = OnMint, fontSize = 13.sp)
                }
            }
        }

        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AdminStat("Total complaints", all.size.toString(), Modifier.weight(1f))
                AdminStat("Pending", all.count { it.status == "pending" }.toString(), Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AdminStat("In progress", all.count { it.status == "in_progress" }.toString(), Modifier.weight(1f))
                AdminStat("Resolved", all.count { it.status == "resolved" }.toString(), Modifier.weight(1f))
            }


            Column(
                Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                    .background(CardBg).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Recent complaints", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    TextButton(onClick = onAllComplaints) {
                        Text("View all", color = Indigo, fontWeight = FontWeight.SemiBold)
                    }
                }
                recent.forEach { c ->
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                            .background(Bg).padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(c.title, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            Text("Room ${c.room} · ${c.category}", color = Muted, fontSize = 12.sp)
                        }
                        StatusBadge(c.status)
                    }
                }
            }


            Column(
                Modifier.fillMaxWidth().clip(card).border(1.dp, Line, card)
                    .background(CardBg).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Complaints by category", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                byCategory.forEach { (name, count) ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(name, color = Ink, fontSize = 14.sp, modifier = Modifier.width(90.dp))
                        Box(
                            Modifier.weight(1f).height(8.dp).clip(CircleShape).background(Forest)
                        ) {
                            Box(
                                Modifier.fillMaxWidth(count / maxCount).height(8.dp)
                                    .clip(CircleShape).background(Indigo)
                            )
                        }
                        Text(
                            count.toString(), color = Ink, fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(28.dp), textAlign = androidx.compose.ui.text.style.TextAlign.End
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminStat(label: String, value: String, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(16.dp)
    Column(modifier.clip(shape).border(1.dp, Line, shape).background(CardBg)) {
        Box(Modifier.fillMaxWidth().height(3.dp).background(Orange))
        Column(Modifier.padding(12.dp)) {
            Text(value, color = Ink, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Muted, fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 900)
@Composable
fun AdminDashboardPreview() {
    ResolvaTheme { AdminDashboardScreen(onAllComplaints = {}, onLogout = {}) }
}