package com.example.myapplication3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
class Task6Activity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val windowSize = calculateWindowSizeClass(this@Task6Activity)

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    AdaptiveApp(
                        windowSize = windowSize.widthSizeClass,
                        modifier = Modifier
                            .fillMaxSize()
                            .systemBarsPadding()
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun AdaptiveApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            Column(
                modifier = modifier,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                ListSection()
                DetailsSection()
            }
        }

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            Row(
                modifier = modifier,
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                ListSection(
                    modifier = Modifier.weight(1f)
                )
                DetailsSection(
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun ListSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Список",
            style = MaterialTheme.typography.titleLarge
        )

        Text(text = "Элемент 1")
        Text(text = "Элемент 2")
        Text(text = "Элемент 3")
    }
}

@Composable
fun DetailsSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Подробности",
            style = MaterialTheme.typography.titleLarge
        )

        Text(text = "Информация об элементе 1.")
        Text(text = "Информация об элементе 2.")
        Text(text = "Информация об элементе 3.")
    }
}
