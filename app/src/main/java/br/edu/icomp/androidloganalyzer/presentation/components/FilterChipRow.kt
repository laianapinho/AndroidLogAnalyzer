package br.edu.icomp.androidloganalyzer.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.edu.icomp.androidloganalyzer.presentation.viewmodel.LogFilter

@Composable
fun FilterChipRow(
    selectedFilter: LogFilter,
    onFilterSelected: (LogFilter) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = selectedFilter == LogFilter.ALL,
            onClick = { onFilterSelected(LogFilter.ALL) },
            label = { Text("Todos") },
            colors = FilterChipDefaults.filterChipColors()
        )

        FilterChip(
            selected = selectedFilter == LogFilter.ERROR,
            onClick = { onFilterSelected(LogFilter.ERROR) },
            label = { Text("Error") },
            colors = FilterChipDefaults.filterChipColors()
        )

        FilterChip(
            selected = selectedFilter == LogFilter.WARNING,
            onClick = { onFilterSelected(LogFilter.WARNING) },
            label = { Text("Warning") },
            colors = FilterChipDefaults.filterChipColors()
        )

        FilterChip(
            selected = selectedFilter == LogFilter.INFO,
            onClick = { onFilterSelected(LogFilter.INFO) },
            label = { Text("Info") },
            colors = FilterChipDefaults.filterChipColors()
        )
    }
}