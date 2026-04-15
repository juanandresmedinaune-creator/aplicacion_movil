package com.example.miperfil.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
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
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.miperfil.R
import com.example.miperfil.viewmodel.ProfileViewModel

// Paleta de colores Apple.com
val AppleWhite = Color(0xFFFFFFFF)
val AppleBlack = Color(0xFF1D1D1F)
val AppleGray = Color(0xFFF5F5F7)
val AppleDarkGray = Color(0xFF86868B)
val AppleBlueLight = Color(0xFF2997FF)
val AppleSeparator = Color(0xFFD2D2D6)

// Colores para cada sección
val HobbyColor = Color(0xFF5856D6)      // Púrpura
val PasatiempoColor = Color(0xFFFF3B30)  // Rojo
val DeporteColor = Color(0xFF34C759)     // Verde
val InteresColor = Color(0xFF007AFF)     // Azul

// Secciones con sus respectivos colores
enum class SectionType(val title: String, val color: Color) {
    HOBBIES("Hobbies", HobbyColor),
    PASATIEMPOS("Pasatiempos", PasatiempoColor),
    DEPORTES("Deportes", DeporteColor),
    INTERESES("Intereses", InteresColor)
}

@Composable
fun MainScreen(vm: ProfileViewModel = viewModel()) {
    val perfil = vm.profile
    val mostrarExtra by vm.showExtra
    var selectedSection by remember { mutableStateOf(SectionType.HOBBIES) }

    val currentList = when (selectedSection) {
        SectionType.HOBBIES -> perfil.hobbies
        SectionType.PASATIEMPOS -> perfil.pasatiempos
        SectionType.DEPORTES -> perfil.deportes
        SectionType.INTERESES -> perfil.intereses
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(AppleWhite),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Hero Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(AppleBlack, Color(0xFF2D2D2F))
                        )
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 60.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Foto de perfil
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.White.copy(alpha = 0.2f), Color.White.copy(alpha = 0.05f))
                                )
                            )
                            .border(1.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("https://lh3.googleusercontent.com/d/1lZxwXiB67OGelp0qUcAy7rg9FoV7VuLP")
                                .crossfade(true)
                                .build(),
                            contentDescription = "Foto de perfil",
                            contentScale = ContentScale.Crop,
                            placeholder = painterResource(R.drawable.ic_no_image),
                            error = painterResource(R.drawable.ic_no_image),
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = perfil.nombre,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Medium,
                        color = AppleWhite,
                        letterSpacing = (-0.5).sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = perfil.programa,
                            fontSize = 18.sp,
                            color = AppleDarkGray,
                            letterSpacing = (-0.2).sp
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color.White.copy(alpha = 0.15f),
                            border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.2f))
                        ) {
                            Text(
                                text = "Semestre ${perfil.semestre}",
                                fontSize = 12.sp,
                                color = AppleDarkGray,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Descripción personal
        item {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = perfil.descripcion,
                fontSize = 21.sp,
                fontWeight = FontWeight.Medium,
                color = AppleBlack,
                textAlign = TextAlign.Center,
                lineHeight = 28.sp,
                modifier = Modifier.padding(horizontal = 32.dp)
            )
        }

        // Botón de información
        item {
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(
                onClick = { vm.toggleExtra() },
                shape = RoundedCornerShape(40.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = AppleBlueLight
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
                    .height(48.dp)
            ) {
                Text(
                    text = if (mostrarExtra) "Ocultar información" else "Ver información personal",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Info extra
        item {
            AnimatedVisibility(
                visible = mostrarExtra,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = AppleGray),
                    elevation = CardDefaults.cardElevation(0.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Información personal",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = AppleBlack
                        )

                        AppleSpecRow("Ciudad", perfil.ciudad, Icons.Outlined.LocationOn)
                        AppleSpecRow("Correo electrónico", perfil.correo, Icons.Outlined.Email)
                        AppleSpecRow("Edad", "${perfil.edad} años", Icons.Outlined.Person)
                    }
                }
            }
        }

        // Título de intereses
        item {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Intereses.",
                fontSize = 34.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppleBlack,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                letterSpacing = (-0.5).sp
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        // Segmented control
        item {
            AppleNavSegmentedControl(
                sections = SectionType.entries.toList(),
                selectedSection = selectedSection,
                onSectionSelected = { selectedSection = it }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Grid de items (2 columnas)
        item {
            val chunkedList = currentList.chunked(2)
            chunkedList.forEach { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        AppleProductCard(
                            text = item,
                            type = selectedSection,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        // Footer
        item {
            Spacer(modifier = Modifier.height(60.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppleGray)
                    .padding(horizontal = 20.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Universidad de Cundinamarca",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = AppleBlack
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = perfil.programa,
                    fontSize = 12.sp,
                    color = AppleDarkGray
                )
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 40.dp),
                    thickness = 0.5.dp,
                    color = AppleSeparator
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Copyright © 2024 Universidad de Cundinamarca",
                    fontSize = 11.sp,
                    color = AppleDarkGray
                )
            }
        }
    }
}

// Componente de especificación estilo Apple con icono
@Composable
fun AppleSpecRow(label: String, value: String, icon: ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                icon,
                contentDescription = label,
                tint = AppleDarkGray,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = label,
                fontSize = 15.sp,
                color = AppleDarkGray
            )
        }
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = AppleBlack
        )
    }
}

// Segmented control con colores sólidos
@Composable
fun AppleNavSegmentedControl(
    sections: List<SectionType>,
    selectedSection: SectionType,
    onSectionSelected: (SectionType) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        sections.forEach { section ->
            val isSelected = section == selectedSection

            Surface(
                shape = RoundedCornerShape(30.dp),
                color = if (isSelected) section.color else Color.Transparent,
                shadowElevation = 0.dp,
                modifier = Modifier
                    .weight(1f)
                    .clickable { onSectionSelected(section) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Indicador visual pequeño
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                if (isSelected) Color.White else section.color.copy(alpha = 0.3f),
                                CircleShape
                            )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = section.title,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                        color = if (isSelected) Color.White else AppleDarkGray
                    )
                }
            }
        }
    }
}

// Tarjeta de producto estilo Apple con colores sólidos
@Composable
fun AppleProductCard(text: String, type: SectionType, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .aspectRatio(1f),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppleGray),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Círculo de color según la sección
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(type.color.copy(alpha = 0.2f), type.color.copy(alpha = 0.05f)),
                            start = Offset(0f, 0f),
                            end = Offset(1f, 1f)
                        ),
                        shape = CircleShape
                    )
                    .border(1.dp, type.color.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                // Icono simple basado en el tipo
                Icon(
                    imageVector = when (type) {
                        SectionType.HOBBIES -> Icons.Filled.Star
                        SectionType.PASATIEMPOS -> Icons.Filled.Favorite
                        SectionType.DEPORTES -> Icons.Filled.DirectionsRun
                        SectionType.INTERESES -> Icons.Filled.Lightbulb
                    },
                    contentDescription = type.title,
                    tint = type.color,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = text,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = AppleBlack,
                textAlign = TextAlign.Center,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Learn more ›",
                fontSize = 13.sp,
                color = type.color
            )
        }
    }
}