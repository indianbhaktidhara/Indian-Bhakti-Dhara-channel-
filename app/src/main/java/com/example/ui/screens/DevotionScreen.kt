package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CreatorPlaybookData
import com.example.data.SacredReading
import com.example.data.local.UserPreferences
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun DevotionScreen(
    preferences: UserPreferences,
    onIncrementJapa: () -> Unit,
    onResetMala: () -> Unit,
    onSelectMantra: (String) -> Unit,
    onSearchChannelTopic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = LocalHapticFeedback.current
    val activeMantra = remember(preferences.selectedMantraId) {
        CreatorPlaybookData.mantras.find { it.id == preferences.selectedMantraId }
            ?: CreatorPlaybookData.mantras.first()
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "japa_section") {
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SelfImprovement,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Column {
                                    Text(
                                        text = "108 Japa Mala",
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                    Text(
                                        text = "${preferences.completedMalas} malas completed",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            IconButton(
                                onClick = onResetMala,
                                modifier = Modifier.testTag("reset_japa_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.RestartAlt,
                                    contentDescription = "Reset current mala count"
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(CreatorPlaybookData.mantras, key = { it.id }) { mantra ->
                                FilterChip(
                                    selected = mantra.id == activeMantra.id,
                                    onClick = { onSelectMantra(mantra.id) },
                                    label = { Text(mantra.deity) },
                                    modifier = Modifier.testTag("mantra_chip_${mantra.id}")
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = activeMantra.sanskritText,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = activeMantra.transliteration,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = activeMantra.meaning,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        JapaMalaRing(
                            count = preferences.japaCount,
                            onTapBead = {
                                if (preferences.japaCount == 107) {
                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                } else {
                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                onIncrementJapa()
                            }
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Tap the sacred ring to count each mantra bead",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item(key = "sacred_shrine_banner") {
                Card(
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(148.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_sacred_shrine),
                            contentDescription = "Sacred temple sunrise artwork",
                            modifier = Modifier.matchParentSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xE0260A04),
                                            Color(0x77260A04)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(18.dp)
                        ) {
                            Text(
                                text = "Bhakti Dhara Library",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color(0xFFFFF5E4)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Explore the core spiritual teachings featured on @indianbhaktidhara.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFF3DEC7)
                            )
                        }
                    }
                }
            }

            items(CreatorPlaybookData.sacredReadings, key = { it.id }) { reading ->
                SacredReadingCard(
                    reading = reading,
                    onSearchChannel = { onSearchChannelTopic(reading.searchKeyword) }
                )
            }

            item(key = "devotion_bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun JapaMalaRing(
    count: Int,
    onTapBead: () -> Unit
) {
    val activeColor = MaterialTheme.colorScheme.primary
    val completedGlow = MaterialTheme.colorScheme.tertiary
    val trackBeadColor = MaterialTheme.colorScheme.outlineVariant
    val centerSurfaceColor = MaterialTheme.colorScheme.surfaceContainerHigh
    val animatedProgress by animateFloatAsState(
        targetValue = count / 108f,
        animationSpec = spring(stiffness = 380f),
        label = "mala_progress"
    )
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = Modifier
            .size(220.dp)
            .clip(CircleShape)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(bounded = true),
                onClick = onTapBead
            )
            .testTag("japa_tap_ring"),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val totalBeads = 36 // Visual ring of 36 beads representing 108 (3 beads per visual dot)
            val center = Offset(size.width / 2f, size.height / 2f)
            val ringRadius = size.minDimension * 0.41f
            val filledDots = (animatedProgress * totalBeads).toInt()

            drawCircle(
                color = centerSurfaceColor,
                radius = ringRadius * 0.78f,
                center = center
            )

            for (i in 0 until totalBeads) {
                val angleRad = (-90.0 + i * (360.0 / totalBeads)) * PI / 180.0
                val bx = center.x + (ringRadius * cos(angleRad)).toFloat()
                val by = center.y + (ringRadius * sin(angleRad)).toFloat()
                val isFilled = i < filledDots
                val isSumeru = i == 0

                val beadRadius = when {
                    isSumeru -> 7.dp.toPx()
                    isFilled -> 5.dp.toPx()
                    else -> 3.6.dp.toPx()
                }
                val beadColor = when {
                    isSumeru -> completedGlow
                    isFilled -> activeColor
                    else -> trackBeadColor
                }
                drawCircle(
                    color = beadColor,
                    radius = beadRadius,
                    center = Offset(bx, by)
                )
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$count",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "of 108 beads",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SacredReadingCard(
    reading: SacredReading,
    onSearchChannel: () -> Unit
) {
    var expanded by rememberSaveable(reading.id) { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sacred_reading_${reading.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = reading.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = reading.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(6.dp)
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = reading.body,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = onSearchChannel,
                        modifier = Modifier.testTag("search_topic_${reading.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Find '${reading.searchKeyword}' videos on channel")
                    }
                }
            }
        }
    }
}
