package com.vishaltulsani.smartexpensetracker.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.vishaltulsani.smartexpensetracker.AppContainer
import com.vishaltulsani.smartexpensetracker.android.ui.SmartExpenseTrackerApp
import com.vishaltulsani.smartexpensetracker.android.ui.theme.SmartExpenseTheme

class MainActivity : ComponentActivity() {
    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        appContainer = AppContainer(
            openAiApiKey = BuildConfig.OPENAI_API_KEY,
            coroutineScope = lifecycleScope,
        )

        setContent {
            SmartExpenseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    SmartExpenseTrackerApp(
                        viewModel = appContainer.expenseViewModel,
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        if (::appContainer.isInitialized) {
            appContainer.close()
        }
        super.onDestroy()
    }
}
