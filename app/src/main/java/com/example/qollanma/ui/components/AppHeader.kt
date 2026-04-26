package com.example.qollanma.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.qollanma.ui.theme.CardBg
import com.example.qollanma.ui.theme.DarkText
import com.example.qollanma.ui.theme.HeaderBg

@Composable
fun AppHeader(
    role: String,
    scalePercent: Int,
    onScaleDown: () -> Unit,
    onScaleReset: () -> Unit,
    onScaleUp: () -> Unit,
    onMenuItem: (HeaderMenuItem) -> Unit,
    onRoleClick: () -> Unit
) {
    var menuOpen by remember { mutableStateOf(false) }

    Surface(
        color = HeaderBg,
        shadowElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ScalePill("A-", onClick = onScaleDown)
            Spacer(Modifier.width(8.dp))
            ScalePill("$scalePercent%", onClick = onScaleReset)
            Spacer(Modifier.width(8.dp))
            ScalePill("A+", onClick = onScaleUp)
            Spacer(Modifier.weight(1f))
            RolePill(role = role, onClick = onRoleClick)
            Box {
                IconButton(onClick = { menuOpen = true }) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "Menyu", tint = DarkText)
                }
                DropdownMenu(
                    expanded = menuOpen,
                    onDismissRequest = { menuOpen = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Adabiyotlar") },
                        onClick = { menuOpen = false; onMenuItem(HeaderMenuItem.References) }
                    )
                    DropdownMenuItem(
                        text = { Text("Reyting") },
                        onClick = { menuOpen = false; onMenuItem(HeaderMenuItem.Rating) }
                    )
                    DropdownMenuItem(
                        text = { Text("Profil") },
                        onClick = { menuOpen = false; onMenuItem(HeaderMenuItem.Profile) }
                    )
                }
            }
        }
    }
}

enum class HeaderMenuItem { References, Rating, Profile }

@Composable
private fun ScalePill(label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(CardBg)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = DarkText)
    }
}

@Composable
private fun RolePill(role: String, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(CardBg)
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Icon(Icons.Filled.Person, contentDescription = null, tint = DarkText, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(6.dp))
        Text(role, fontSize = 13.sp, color = DarkText)
    }
}
