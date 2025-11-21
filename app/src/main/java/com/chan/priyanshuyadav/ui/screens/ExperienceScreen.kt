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
import com.chan.priyanshuyadav.data.model.Experience
import com.chan.priyanshuyadav.data.DummyData
import com.chan.priyanshuyadav.ui.components.SectionTitle
import com.chan.priyanshuyadav.utils.glassEffect

@Composable
fun ExperienceScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    val experiences: List<Experience> = DummyData.experiences

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        SectionTitle(title = "Experience")

        Spacer(modifier = Modifier.height(16.dp))

        experiences.forEach { exp ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .glassEffect()
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        text = exp.role,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = exp.company,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = exp.period,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = exp.details.joinToString("\n"),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}