package id.nusawander.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaWanderTheme
import id.nusawander.app.core.navigation.NusaAppNavigation

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NusaWanderTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = NusaColors.Surface
                ) {
                    NusaAppNavigation()
                }
            }
        }
    }
}
