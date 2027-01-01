package com.koftamainee.glucolog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import com.koftamainee.glucolog.data.ThemeMode
import com.koftamainee.glucolog.data.xdrip.XdripBroadcast
import com.koftamainee.glucolog.data.xdrip.XdripWatchdog
import com.koftamainee.glucolog.ui.AppNavHost
import com.koftamainee.glucolog.ui.theme.GlucologTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as GlucologApp).container
        XdripWatchdog.schedule(this)
        XdripBroadcast.register(this)
        setContent {
            val themeMode by container.settingsDataStore.themeMode.collectAsState(
                initial = ThemeMode.SYSTEM
            )
            val darkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
            }
            GlucologTheme(darkTheme = darkTheme) {
                AppNavHost(container = container)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GlucologPreview() {
    GlucologTheme {
        androidx.compose.material3.Text("Glucolog")
    }
}
