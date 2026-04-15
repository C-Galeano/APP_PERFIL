package com.cristian.profileapp.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cristian.profileapp.R
import com.cristian.profileapp.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModelInstance: ProfileViewModel = viewModel()) {
    val profile by viewModelInstance.profile.collectAsState()
    val showPersonalInfo by viewModelInstance.showPersonalInfo.collectAsState()
    val showHobbies by viewModelInstance.showHobbies.collectAsState()
    val showPastimes by viewModelInstance.showPastimes.collectAsState()
    val showSports by viewModelInstance.showSports.collectAsState()
    val showInterests by viewModelInstance.showInterests.collectAsState()
    val context = LocalContext.current

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientBackground),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // ── HEADER ──────────────────────────────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(48.dp))

            // Profile picture
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4FC3F7))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.profile_photo),
                    contentDescription = "Foto de perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = profile.fullName,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = profile.academicProgram,
                fontSize = 15.sp,
                color = Color(0xFF4FC3F7),
                textAlign = TextAlign.Center
            )

            Text(
                text = profile.semester,
                fontSize = 14.sp,
                color = Color(0xFFB0BEC5),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Description card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0x33FFFFFF))
            ) {
                Text(
                    text = profile.description,
                    fontSize = 14.sp,
                    color = Color(0xFFECEFF1),
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // ── SECCIÓN: INFORMACIÓN PERSONAL ───────────────────────────────────
        item {
            SectionHeader(
                title = "Información Personal",
                icon = Icons.Default.Person,
                isExpanded = showPersonalInfo,
                onToggle = { viewModelInstance.togglePersonalInfo() }
            )
            AnimatedVisibility(
                visible = showPersonalInfo,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x22FFFFFF))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        InfoRow(icon = Icons.Default.Cake, label = "Edad", value = "${profile.age} años")
                        InfoRow(icon = Icons.Default.LocationOn, label = "Ciudad", value = profile.city)
                        InfoRow(icon = Icons.Default.Email, label = "Correo", value = profile.email)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── SECCIÓN: HOBBIES ────────────────────────────────────────────────
        item {
            SectionHeader(
                title = "Hobbies",
                icon = Icons.Default.Stars,
                isExpanded = showHobbies,
                onToggle = { viewModelInstance.toggleHobbies() }
            )
            AnimatedVisibility(
                visible = showHobbies,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(profile.hobbies) { hobby ->
                        val url = when (hobby) {
                            "Ver Stand-up Comedy" -> "https://www.instagram.com/explore/tags/standupcomedy/"
                            "Hacer Stand-up Comedy" -> "https://wa.me/"
                            else -> null
                        }
                        ChipItem(
                            text = hobby,
                            color = Color(0xFF4FC3F7),
                            url = url,
                            onLinkClick = { link ->
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                                context.startActivity(intent)
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── SECCIÓN: PASATIEMPOS ────────────────────────────────────────────
        item {
            SectionHeader(
                title = "Pasatiempos",
                icon = Icons.Default.EmojiEmotions,
                isExpanded = showPastimes,
                onToggle = { viewModelInstance.togglePastimes() }
            )
            AnimatedVisibility(
                visible = showPastimes,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    profile.pastimes.forEach { pastime ->
                        BulletItem(text = pastime)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── SECCIÓN: DEPORTES ───────────────────────────────────────────────
        item {
            SectionHeader(
                title = "Deportes Favoritos",
                icon = Icons.Default.SportsSoccer,
                isExpanded = showSports,
                onToggle = { viewModelInstance.toggleSports() }
            )
            AnimatedVisibility(
                visible = showSports,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(profile.sports) { sport ->
                        ChipItem(text = sport, color = Color(0xFF81C784))
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── SECCIÓN: INTERESES ──────────────────────────────────────────────
        item {
            SectionHeader(
                title = "Intereses Personales",
                icon = Icons.Default.Lightbulb,
                isExpanded = showInterests,
                onToggle = { viewModelInstance.toggleInterests() }
            )
            AnimatedVisibility(
                visible = showInterests,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    profile.interests.forEach { interest ->
                        BulletItem(text = interest)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── FOOTER ───────────────────────────────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Universidad de Cundinamarca • 2025",
                fontSize = 12.sp,
                color = Color(0x88FFFFFF),
                textAlign = TextAlign.Center
            )
        }
    }
}

// ── COMPONENTES REUTILIZABLES ────────────────────────────────────────────────

@Composable
fun SectionHeader(
    title: String,
    icon: ImageVector,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x44FFFFFF)),
        onClick = onToggle
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFF4FC3F7),
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
            Icon(
                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = if (isExpanded) "Ocultar" else "Mostrar",
                tint = Color(0xFFB0BEC5)
            )
        }
    }
}

@Composable
fun InfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF4FC3F7),
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "$label: ",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFFB0BEC5)
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = Color.White
        )
    }
}

@Composable
fun ChipItem(
    text: String,
    color: Color,
    url: String? = null,
    onLinkClick: ((String) -> Unit)? = null
) {
    val isClickable = url != null && onLinkClick != null
    Surface(
        shape = RoundedCornerShape(50),
        color = if (isClickable) color.copy(alpha = 0.3f) else color.copy(alpha = 0.2f),
        modifier = if (isClickable) {
            Modifier.clickable { onLinkClick!!(url!!) }
        } else Modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            Text(
                text = text,
                fontSize = 13.sp,
                color = color,
                fontWeight = FontWeight.Medium
            )
            if (isClickable) {
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = if (url!!.contains("instagram")) Icons.Default.CameraAlt
                    else Icons.Default.Chat,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
fun BulletItem(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(Color(0xFF4FC3F7))
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            color = Color(0xFFECEFF1)
        )
    }
}