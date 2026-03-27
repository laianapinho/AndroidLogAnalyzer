package br.edu.icomp.androidloganalyzer.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.edu.icomp.androidloganalyzer.domain.model.LogSummary

@Composable
fun DashboardSection(
    summary: LogSummary
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SummaryCard(
                title = "Total",
                value = summary.total.toString(),
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                title = "Errors",
                value = summary.errorCount.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SummaryCard(
                title = "Warnings",
                value = summary.warningCount.toString(),
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                title = "Infos",
                value = summary.infoCount.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        SummaryCard(
            title = "Categoria dominante",
            value = summary.topCategory,
            modifier = Modifier.fillMaxWidth()
        )
    }
}