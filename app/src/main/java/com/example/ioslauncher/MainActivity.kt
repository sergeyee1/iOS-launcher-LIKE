package com.example.ioslauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.example.ioslauncher.ui.screen.HomeScreen
import com.example.ioslauncher.ui.theme.iOSLauncherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable edge-to-edge layout so wallpaper shows fully behind system bars
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            iOSLauncherTheme {
                HomeScreen()
            }
        }
    }

    // Launchers should not finish on back press
    override fun onBackPressed() {
        // Do nothing on back press in home launcher
    }
}
