package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ExamBankData
import com.example.data.PriorityBadgeType
import com.example.ui.components.AcademicCard
import com.example.ui.components.BulletRow
import com.example.ui.components.PriorityBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BadgeHighPriorityBg
import com.example.ui.theme.BadgeHighPriorityFg
import com.example.ui.theme.BadgeNumericalBg
import com.example.ui.theme.BadgeNumericalFg
import com.example.ui.theme.ForceVectorColor
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateDark
import com.example.ui.theme.SlateMuted
import com.example.ui.theme.SlateSurface

@Composable
fun ExamBankScreen(
    subTab: Int,
    onSelectSubTab: (Int) -> Unit,
    selections: Map<Int, Int>,
    revealed: Set<Int>,
    onSelectOption: (Int, Int) -> Unit,
    onResetMcqs: () -> Unit,
    modifier: Modifier = Modifier
) {
    val correctCount = ExamBankData.mcqItems.count { selections[it.number] == it.correctIndex }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("exam_bank_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(modifier = Modifier.fillMaxWidth().widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "University & Competitive Prep",
                    title = "Exam Question Bank",
                    subtitle = "15 concise 2-Mark Q&As, 6 Part-B questions, and 8 interactive GATE/ESE MCQs."
                )
                Spacer(modifier = Modifier.height(10.dp))
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    listOf("2-Mark (15)", "Part B (6)", "MCQs (8)").forEachIndexed { idx, label ->
                        SegmentedButton(
                            selected = subTab == idx,
                            onClick = { onSelectSubTab(idx) },
                            shape = SegmentedButtonDefaults.itemShape(idx, 3),
                            colors = SegmentedButtonDefaults.colors(
                                activeContainerColor = NavyPrimary,
                                activeContentColor = PureWhite
                            ),
                            modifier = Modifier.testTag("exam_subtab_$idx")
                        ) { Text(label) }
                    }
                }
            }
        }

        when (subTab) {
            0 -> {
                items(ExamBankData.twoMarkQuestions, key = { it.number }) { qa ->
                    AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                        Text(
                            text = "Q${qa.number}. ${qa.question}",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = qa.answer,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateDark
                        )
                    }
                }
            }

            1 -> {
                items(ExamBankData.partBQuestions, key = { it.number }) { pq ->
                    AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            PriorityBadge(PriorityBadgeType.HIGH_PRIORITY)
                            Text(pq.marks, style = MaterialTheme.typography.labelSmall, color = SlateMuted)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${pq.number}. ${pq.question}",
                            style = MaterialTheme.typography.titleMedium,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Key Marking Scheme Points", style = MaterialTheme.typography.labelLarge, color = SlateMuted)
                        pq.keyPoints.forEach { BulletRow(it) }
                    }
                }
            }

            else -> {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(NavyPrimary)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Score: $correctCount / ${ExamBankData.mcqItems.size}  (Attempted: ${selections.size})",
                            style = MaterialTheme.typography.titleSmall,
                            color = PureWhite
                        )
                        TextButton(
                            onClick = onResetMcqs,
                            modifier = Modifier.testTag("mcq_reset_button")
                        ) {
                            Icon(Icons.Outlined.Refresh, contentDescription = "Reset quiz", tint = PureWhite)
                            Text(" Reset", color = PureWhite)
                        }
                    }
                }

                items(ExamBankData.mcqItems, key = { it.number }) { mcq ->
                    val chosen = selections[mcq.number]
                    val isRevealed = mcq.number in revealed
                    AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Question ${mcq.number}",
                                style = MaterialTheme.typography.labelLarge,
                                color = SlateMuted
                            )
                            Text(
                                text = mcq.tag,
                                style = MaterialTheme.typography.labelSmall,
                                color = NavyPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(mcq.question, style = MaterialTheme.typography.titleSmall, color = NavyPrimary)
                        Spacer(modifier = Modifier.height(8.dp))

                        mcq.options.forEachIndexed { oIdx, opt ->
                            val isSelected = chosen == oIdx
                            val isRight = oIdx == mcq.correctIndex
                            val (bg, border, fg) = when {
                                isRevealed && isRight -> Triple(BadgeNumericalBg, BadgeNumericalFg, BadgeNumericalFg)
                                isRevealed && isSelected && !isRight -> Triple(BadgeHighPriorityBg, ForceVectorColor, BadgeHighPriorityFg)
                                else -> Triple(SlateSurface, SlateBorder, SlateDark)
                            }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                                    .clickable { onSelectOption(mcq.number, oIdx) }
                                    .testTag("mcq_${mcq.number}_opt_$oIdx"),
                                shape = RoundedCornerShape(8.dp),
                                color = bg,
                                border = BorderStroke(1.dp, border)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "${('A' + oIdx)}.  $opt",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = if (isRevealed && isRight) FontWeight.SemiBold else FontWeight.Normal
                                        ),
                                        color = fg,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isRevealed && isRight) {
                                        Icon(Icons.Filled.CheckCircle, contentDescription = "Correct option", tint = BadgeNumericalFg)
                                    } else if (isRevealed && isSelected && !isRight) {
                                        Icon(Icons.Filled.Cancel, contentDescription = "Incorrect option", tint = ForceVectorColor)
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(visible = isRevealed) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(BadgeNumericalBg.copy(alpha = 0.6f))
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = "Explanation (Correct: ${'A' + mcq.correctIndex})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = BadgeNumericalFg
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = mcq.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateDark
                                )
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
