package hr.algebra.dnd5e

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import hr.algebra.dnd5e.ui.login.LoginScreen
import hr.algebra.dnd5e.ui.navigation.AppNavHost
import hr.algebra.dnd5e.ui.theme.CharacterHandbookTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val authRepository = (application as Dnd5eApplication).repositoryFactory.authRepository

        setContent {
            CharacterHandbookTheme {
                val isLoggedIn by authRepository.isLoggedIn.collectAsStateWithLifecycle(initialValue = null)

                Surface(modifier = Modifier.fillMaxSize()) {
                    when (isLoggedIn) {
                        null -> {}
                        false -> LoginScreen()
                        true -> AppNavHost(
                            onLogout = { lifecycleScope.launch { authRepository.logout() } }
                        )
                    }
                }
            }
        }
    }
}

