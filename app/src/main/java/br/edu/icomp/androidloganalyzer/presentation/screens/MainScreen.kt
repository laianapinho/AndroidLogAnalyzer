package br.edu.icomp.androidloganalyzer.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.edu.icomp.androidloganalyzer.presentation.components.DashboardSection
import br.edu.icomp.androidloganalyzer.presentation.components.FilterChipRow
import br.edu.icomp.androidloganalyzer.presentation.components.LogItemCard
import br.edu.icomp.androidloganalyzer.presentation.viewmodel.LogViewModel

@Composable
fun MainScreen(
    logViewModel: LogViewModel = viewModel()
) {
    val logs = logViewModel.filteredLogs
    val selectedFilter = logViewModel.selectedFilter
    val summary = logViewModel.summary

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Text(
            text = "Android Log Analyzer",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Ferramenta de análise e interpretação de logs Android",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Resumo e lista de logs analisados",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        DashboardSection(summary = summary)

        Spacer(modifier = Modifier.height(12.dp))

        FilterChipRow(
            selectedFilter = selectedFilter,
            onFilterSelected = { filter ->
                logViewModel.applyFilter(filter)
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (logs.isEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Nenhum log encontrado",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Tente selecionar outro filtro para visualizar mais registros.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemsIndexed(logs) { _, log ->
                    LogItemCard(log = log)
                }
            }
        }
    }
}