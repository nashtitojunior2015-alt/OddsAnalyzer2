package com.oddsanalyzer.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OddsAnalyzerApp() }
    }
}

@Composable
fun OddsAnalyzerApp() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("ODDS ANALYZER", style = MaterialTheme.typography.headlineMedium)
                Text("Automatic pre-match football analysis", style = MaterialTheme.typography.bodyMedium)
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("System status", style = MaterialTheme.typography.titleLarge)
                        Text("Backend connection will be configured in the API integration phase.")
                        Text("Provider: not configured")
                        Text("Market: 1X2 · Collection: pre-match")
                    }
                }
                Text("Today's opportunities", style = MaterialTheme.typography.titleLarge)
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("No live provider data yet")
                        Text("This starter does not generate fictional fixtures or betting recommendations.")
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { }) { Text("Refresh") }
                    Button(onClick = { }) { Text("Settings") }
                }
                Text(
                    "Analysis is uncertain. No selection is guaranteed.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
