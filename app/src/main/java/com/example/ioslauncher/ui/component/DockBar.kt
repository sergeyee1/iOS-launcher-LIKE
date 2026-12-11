package com.example.ioslauncher.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import androidx.compose.foundation.Image
import com.example.ioslauncher.model.AppInfo
import com.example.ioslauncher.ui.theme.GlassBackground
import com.example.ioslauncher.ui.theme.GlassBorder

@Composable
fun DockBar(
    dockApps: List<AppInfo>,
    allApps: List<AppInfo>,
    onAppClick: (String) -> Unit
) {
    // If dockApps are not explicitly provided, pick the first 4 apps or default apps
    val appsToDisplay = if (dockApps.size >= 4) {
        dockApps.take(4)
    } else {
        val filled = dockApps.toMutableList()
        val remaining = allApps.filter { app -> filled.none { it.packageName == app.packageName } }
        for (app in remaining) {
            if (filled.size >= 4) break
            filled.add(app)
        }
        filled.take(4)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp)
            .height(96.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(GlassBackground)
            .border(1.dp, GlassBorder, RoundedCornerShape(32.dp))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            appsToDisplay.forEach { app ->
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onAppClick(app.packageName) },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(model = app.icon),
                        contentDescription = app.label,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
