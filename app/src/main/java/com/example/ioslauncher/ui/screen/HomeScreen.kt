package com.example.ioslauncher.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ContextCompat
import androidx.compose.ui.platform.LocalContext
import com.example.ioslauncher.model.AppInfo
import com.example.ioslauncher.ui.component.AppGridPager
import com.example.ioslauncher.ui.component.DockBar
import com.example.ioslauncher.util.AppLoader
import kotlinx.coroutines.launch

@Composable
fun HomeScreen() {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var apps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }

    LaunchedEffect(Unit) {
        apps = AppLoader.getInstalledApps(context)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // App Grid Pages (4 columns, horizontal swipe)
        AppGridPager(
            apps = apps,
            onAppClick = { packageName ->
                AppLoader.launchApp(context, packageName)
            }
        )

        // Glassmorphism Dock Bar at the bottom
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
        ) {
            DockBar(
                dockApps = apps,
                allApps = apps,
                onAppClick = { packageName ->
                    AppLoader.launchApp(context, packageName)
                }
            )
        }
    }
}
