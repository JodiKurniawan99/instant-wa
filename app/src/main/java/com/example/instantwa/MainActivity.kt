package com.example.instantwa

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import com.example.instantwa.navigation.NavRoute
import com.example.instantwa.ui.screens.HomeScreen
import com.example.instantwa.ui.screens.ScannerScreen
import com.example.instantwa.ui.theme.InstantWATheme
import com.example.instantwa.ui.viewmodel.InstantWAViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InstantWATheme {
                InstantWAApp()
            }
        }
    }
}

@Composable
fun InstantWAApp() {
    val backStack = rememberNavBackStack(NavRoute.Home)
    val globalViewModel: InstantWAViewModel = viewModel()
    val context = LocalContext.current
    
    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeAt(backStack.size - 1)
            } else {
                (context as? Activity)?.finish()
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<NavRoute.Home> {
                HomeScreen(
                    viewModel = globalViewModel,
                    onNavigateToScanner = {
                        backStack.add(NavRoute.Scanner)
                    }
                )
            }
            entry<NavRoute.Scanner> {
                ScannerScreen(
                    onNumberDetected = { number ->
                        globalViewModel.updatePhoneNumber(number)
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.size - 1)
                        }
                    },
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.size - 1)
                        } else {
                            (context as? Activity)?.finish()
                        }
                    }
                )
            }
        }
    )
}
