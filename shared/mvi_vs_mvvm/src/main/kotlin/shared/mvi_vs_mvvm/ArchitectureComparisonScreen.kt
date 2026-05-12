package shared.mvi_vs_mvvm

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Live Sports Bidding Tracker - Architecture Comparison
 * 
 * Why: This screen demonstrates how Compose consumes state from both MVVM and MVI.
 * Note the difference in how the UI interacts with the ViewModels.
 */

@Composable
fun ArchitectureComparisonScreen(
    mvvmViewModel: LegacyMvvmViewModel,
    mviViewModel: ModernMviViewModel
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Live Sports Bidding Comparison", 
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            // MVVM Side
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Legacy MVVM", 
                    style = MaterialTheme.typography.titleLarge, 
                    color = Color.Gray
                )
                Text(
                    text = "Observe multiple flows", 
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                MvvmContent(mvvmViewModel)
            }

            // Simple divider
            Box(modifier = Modifier.fillMaxHeight().width(1.dp).padding(horizontal = 8.dp))

            // MVI Side
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Modern MVI", 
                    style = MaterialTheme.typography.titleLarge, 
                    color = Color(0xFF6200EE)
                )
                Text(
                    text = "Single state object", 
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                MviContent(mviViewModel)
            }
        }
    }
}

@Composable
fun MvvmContent(viewModel: LegacyMvvmViewModel) {
    // Why: In MVVM, we have to observe multiple individual states separately.
    val bids by viewModel.bids.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    if (isLoading) {
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
    } else {
        Button(
            onClick = { viewModel.placeBid("NBA Final", 50) },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("Bid $50")
        }
        LazyColumn {
            items(bids) { bid ->
                Text(
                    text = bid, 
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
    }
}

@Composable
fun MviContent(viewModel: ModernMviViewModel) {
    // Why: In MVI, we observe a single unified state object. 
    // This ensures the UI is always in a consistent state.
    val state by viewModel.state.collectAsState()

    if (state.isLoading) {
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
    } else {
        // Why: Actions are sent as Intents rather than calling functions directly.
        Button(
            onClick = { viewModel.handleIntent(BiddingIntent.PlaceBid("Super Bowl", 100)) },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("Bid $100")
        }
        LazyColumn {
            items(state.bids) { bid ->
                Text(
                    text = bid, 
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
    }
}
