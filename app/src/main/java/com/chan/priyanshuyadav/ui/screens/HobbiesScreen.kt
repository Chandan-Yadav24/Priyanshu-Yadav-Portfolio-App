package com.chan.priyanshuyadav.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.chan.priyanshuyadav.data.model.Hobby
import com.chan.priyanshuyadav.data.DummyData
import com.chan.priyanshuyadav.ui.components.SectionTitle
import com.chan.priyanshuyadav.utils.glassEffect
import kotlinx.coroutines.launch

@Composable
fun HobbiesScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    val hobbies: List<Hobby> = DummyData.hobbies

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        SectionTitle(title = "Hobbies")

        Spacer(modifier = Modifier.height(16.dp))

        hobbies.forEach { hobby ->
            HobbyItem(hobby)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun HobbyItem(hobby: Hobby) {
    var pressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = 0.4f, stiffness = 300f),
        label = "HobbyCardScale"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .glassEffect()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                pressed = true
                scope.launch {
                    kotlinx.coroutines.delay(150)
                    pressed = false
                }
            }
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            val icon: Painter = painterResource(id = hobby.iconRes)
            Image(
                painter = icon,
                contentDescription = hobby.name,
                modifier = Modifier
                    .size(40.dp)
                    .padding(end = 12.dp)
            )
            Column {
                Text(
                    text = hobby.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = hobby.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
