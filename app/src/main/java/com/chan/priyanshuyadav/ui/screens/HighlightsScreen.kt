package com.chan.priyanshuyadav.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.chan.priyanshuyadav.data.model.Highlight
import com.chan.priyanshuyadav.data.DummyData
import com.chan.priyanshuyadav.ui.components.SectionTitle
import com.chan.priyanshuyadav.utils.glassEffect

@Composable
fun HighlightsScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    val highlightsList: List<Highlight> = DummyData.highlights

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        SectionTitle(title = "Highlights")

        Spacer(modifier = Modifier.height(16.dp))

        highlightsList.forEach { highlight ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .glassEffect()
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = highlight.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = highlight.description,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}