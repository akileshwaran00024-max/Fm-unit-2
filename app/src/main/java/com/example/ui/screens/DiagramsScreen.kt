package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import com.example.ui.components.EulerStreamlineDiagram
import com.example.ui.components.FlowNetDiagram
import com.example.ui.components.OrificeAndPitotDiagram
import com.example.ui.components.PipeBendForceDiagram
import com.example.ui.components.SectionHeader
import com.example.ui.components.VenturimeterDiagram
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.SlateMuted

@Composable
fun DiagramsScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("diagrams_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                eyebrow = "Offline Vector Schematics",
                title = "Labeled Engineering Diagrams",
                subtitle = "Reproduction-ready exam sketches for derivations and Part-B answers.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        items(ContentNotesData.diagramSpecs, key = { it.id }) { spec ->
            AcademicCard(modifier = Modifier.widthIn(max = 760.dp)) {
                Text(
                    text = spec.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = spec.caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateMuted
                )
                Spacer(modifier = Modifier.height(10.dp))
                when (spec.id) {
                    "euler" -> EulerStreamlineDiagram()
                    "venturi" -> VenturimeterDiagram()
                    "orifice_pitot" -> OrificeAndPitotDiagram()
                    "pipe_bend" -> PipeBendForceDiagram()
                    "flow_net" -> FlowNetDiagram()
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Exam Sketching Tips",
                    style = MaterialTheme.typography.labelLarge,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                spec.examHighlights.forEach { tip -> BulletRow(tip) }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
