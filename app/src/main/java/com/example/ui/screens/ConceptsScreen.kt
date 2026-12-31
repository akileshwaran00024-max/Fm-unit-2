package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.ContentNotesData
import com.example.ui.components.AcademicCard
import com.example.ui.components.BulletRow
import com.example.ui.components.ComparisonTableCard
import com.example.ui.components.EquationBox
import com.example.ui.components.PriorityBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SlateMuted

@Composable
fun ConceptsScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("concepts_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                eyebrow = "Syllabus Coverage • Topics 1–11",
                title = "Concept Notes & Comparison Tables",
                subtitle = "Exam-prioritized theory notes followed by four high-yield comparison matrices.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        items(ContentNotesData.conceptTopics, key = { it.id }) { topic ->
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Topic ${topic.id} of 11",
                        style = MaterialTheme.typography.labelSmall,
                        color = SlateMuted
                    )
                    PriorityBadge(topic.badge)
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = topic.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateMuted
                )
                Spacer(modifier = Modifier.height(8.dp))
                topic.bulletPoints.forEach { bp -> BulletRow(bp) }
                if (!topic.keyEquation.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    EquationBox(equation = topic.keyEquation, label = "KEY RELATION")
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionHeader(
                eyebrow = "Side-by-Side Revision",
                title = "Exam Comparison Tables",
                subtitle = "Frequently asked 2-mark and Part-B distinction questions.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        items(ContentNotesData.comparisonTables, key = { it.title }) { table ->
            ComparisonTableCard(
                table = table,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
