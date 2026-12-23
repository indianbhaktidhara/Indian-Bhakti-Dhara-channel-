package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CreatorPlaybookData
import com.example.data.StrategyPlaybookItem
import com.example.data.TitleAnalysisResult
import com.example.data.VideoTopicIdea
import com.example.data.model.BhaktiVideo

@Composable
fun CreatorHubScreen(
    plannedTopicIds: Set<String>,
    titleDraft: String,
    titleAnalysis: TitleAnalysisResult,
    channelVideos: List<BhaktiVideo>,
    onTogglePlannedTopic: (String) -> Unit,
    onTitleDraftChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeSection by rememberSaveable { mutableIntStateOf(0) }
    var selectedPillar by rememberSaveable { mutableStateOf("All") }

    val pillars = remember {
        listOf("All", "Sanwariya Seth", "Shiva & Philosophy", "Aarti & Shorts", "Hanuman & Ram", "Life & Wisdom")
    }
    val filteredIdeas = remember(selectedPillar) {
        if (selectedPillar == "All") {
            CreatorPlaybookData.tenVideoIdeas
        } else {
            CreatorPlaybookData.tenVideoIdeas.filter { it.pillar == selectedPillar }
        }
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "creator_header") {
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_bhakti_emblem),
                                contentDescription = "Indian Bhakti Dhara profile picture",
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, Color(0xFFF4C56A), CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Text(
                                text = "Creator Growth Studio",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Text(
                            text = "Tailored growth blueprint, 10 high-retention video topics, and title CTR analyzer for @indianbhaktidhara.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.88f)
                        )
                    }
                }
            }

            item(key = "creator_tabs") {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = activeSection == 0,
                        onClick = { activeSection = 0 },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 3),
                        modifier = Modifier.testTag("creator_tab_ideas")
                    ) {
                        Text("10 Ideas")
                    }
                    SegmentedButton(
                        selected = activeSection == 1,
                        onClick = { activeSection = 1 },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 3),
                        modifier = Modifier.testTag("creator_tab_title_lab")
                    ) {
                        Text("Title Lab")
                    }
                    SegmentedButton(
                        selected = activeSection == 2,
                        onClick = { activeSection = 2 },
                        shape = SegmentedButtonDefaults.itemShape(index = 2, count = 3),
                        modifier = Modifier.testTag("creator_tab_strategy")
                    ) {
                        Text("Strategy")
                    }
                }
            }

            when (activeSection) {
                0 -> {
                    item(key = "ideas_progress") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "10 High-Retention Video Ideas",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = "${plannedTopicIds.size}/10 planned",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    item(key = "ideas_pillar_filter") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(pillars, key = { it }) { pillar ->
                                FilterChip(
                                    selected = selectedPillar == pillar,
                                    onClick = { selectedPillar = pillar },
                                    label = { Text(pillar) },
                                    modifier = Modifier.testTag("idea_pillar_$pillar")
                                )
                            }
                        }
                    }

                    itemsIndexed(filteredIdeas, key = { _, idea -> idea.id }) { index, idea ->
                        VideoIdeaCard(
                            index = CreatorPlaybookData.tenVideoIdeas.indexOf(idea) + 1,
                            idea = idea,
                            isPlanned = idea.id in plannedTopicIds,
                            onTogglePlanned = { onTogglePlannedTopic(idea.id) },
                            onTestInTitleLab = {
                                onTitleDraftChange(idea.title)
                                activeSection = 1
                            }
                        )
                    }
                }

                1 -> {
                    item(key = "title_optimizer_section") {
                        TitleOptimizerPanel(
                            titleDraft = titleDraft,
                            analysis = titleAnalysis,
                            channelVideos = channelVideos,
                            onTitleDraftChange = onTitleDraftChange
                        )
                    }
                }

                else -> {
                    items(CreatorPlaybookData.strategyPlaybook, key = { it.id }) { item ->
                        StrategyCard(item = item)
                    }
                }
            }

            item(key = "creator_bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun VideoIdeaCard(
    index: Int,
    idea: VideoTopicIdea,
    isPlanned: Boolean,
    onTogglePlanned: () -> Unit,
    onTestInTitleLab: () -> Unit
) {
    val context = LocalContext.current
    var copied by remember { mutableStateOf(false) }

    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("topic_idea_card_${idea.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "#$index",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = idea.pillar,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                IconButton(
                    onClick = onTogglePlanned,
                    modifier = Modifier.testTag("plan_idea_button_${idea.id}")
                ) {
                    Icon(
                        imageVector = if (isPlanned) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                        contentDescription = if (isPlanned) "Marked as planned" else "Mark as planned",
                        tint = if (isPlanned) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = idea.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Format: ${idea.format}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Opening Hook: ${idea.hook}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Why it grows subscribers: ${idea.whyItWorks}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Thumbnail Concept: ${idea.thumbnailTip}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onTestInTitleLab,
                    modifier = Modifier.testTag("test_title_${idea.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Title Lab")
                }

                TextButton(
                    onClick = {
                        copyTextToClipboard(context, "Video Idea", idea.title)
                        copied = true
                    },
                    modifier = Modifier.testTag("copy_idea_${idea.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (copied) "Copied" else "Copy Title")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TitleOptimizerPanel(
    titleDraft: String,
    analysis: TitleAnalysisResult,
    channelVideos: List<BhaktiVideo>,
    onTitleDraftChange: (String) -> Unit
) {
    val context = LocalContext.current
    val animatedScore by animateFloatAsState(
        targetValue = analysis.score / 100f,
        animationSpec = spring(stiffness = 300f),
        label = "title_score"
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "YouTube Title CTR Lab",
                    style = MaterialTheme.typography.titleLarge
                )
                OutlinedTextField(
                    value = titleDraft,
                    onValueChange = onTitleDraftChange,
                    label = { Text("Draft Video Title") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("title_lab_input"),
                    minLines = 2,
                    maxLines = 3
                )

                if (channelVideos.isNotEmpty()) {
                    Text(
                        text = "Test with a recent upload from your channel:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(channelVideos.take(5), key = { it.videoId }) { video ->
                            AssistChip(
                                onClick = { onTitleDraftChange(video.title) },
                                label = {
                                    Text(
                                        text = video.title.take(28) + if (video.title.length > 28) "…" else ""
                                    )
                                }
                            )
                        }
                    }
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "CTR & Discovery Score",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "${analysis.score} / 100",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                LinearProgressIndicator(
                    progress = { animatedScore },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(6.dp))
                )

                Text(
                    text = analysis.lengthStatus,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (analysis.strengthTags.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        analysis.strengthTags.forEach { tag ->
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = tag,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                if (analysis.improvements.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "How to boost clicks:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        analysis.improvements.forEach { tip ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Lightbulb,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = tip,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }

        if (analysis.suggestedRewrites.isNotEmpty()) {
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Optimized Rewrite Suggestions",
                        style = MaterialTheme.typography.titleMedium
                    )
                    analysis.suggestedRewrites.forEachIndexed { idx, suggestion ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = suggestion,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        onTitleDraftChange(suggestion)
                                        copyTextToClipboard(context, "Optimized Title", suggestion)
                                    },
                                    modifier = Modifier.testTag("apply_rewrite_$idx")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ContentCopy,
                                        contentDescription = "Apply and copy rewrite"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StrategyCard(item: StrategyPlaybookItem) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = item.impactLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Text(
                text = item.area,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Current Pattern: ${item.diagnosis}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Action Plan: ${item.actionPlan}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

private fun copyTextToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(ClipboardManager::class.java)
    clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
}
