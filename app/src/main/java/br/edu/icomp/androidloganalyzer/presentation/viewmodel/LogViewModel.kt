package br.edu.icomp.androidloganalyzer.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import br.edu.icomp.androidloganalyzer.data.repository.LogRepository
import br.edu.icomp.androidloganalyzer.domain.model.LogEntry
import br.edu.icomp.androidloganalyzer.domain.model.LogSummary

class LogViewModel : ViewModel() {

    private val repository = LogRepository()

    private var allLogs by mutableStateOf<List<LogEntry>>(emptyList())

    var selectedFilter by mutableStateOf(LogFilter.ALL)
        private set

    var filteredLogs by mutableStateOf<List<LogEntry>>(emptyList())
        private set

    var summary by mutableStateOf(
        LogSummary(
            total = 0,
            errorCount = 0,
            warningCount = 0,
            infoCount = 0,
            topCategory = "NONE"
        )
    )
        private set

    init {
        loadLogs()
    }

    private fun loadLogs() {
        allLogs = repository.getLogs()
        applyFilter(selectedFilter)
    }

    fun applyFilter(filter: LogFilter) {
        selectedFilter = filter

        filteredLogs = when (filter) {
            LogFilter.ALL -> allLogs
            LogFilter.ERROR -> allLogs.filter { it.level.equals("ERROR", ignoreCase = true) }
            LogFilter.WARNING -> allLogs.filter { it.level.equals("WARNING", ignoreCase = true) }
            LogFilter.INFO -> allLogs.filter { it.level.equals("INFO", ignoreCase = true) }
        }

        updateSummary()
    }

    private fun updateSummary() {
        val errors = filteredLogs.count { it.level.equals("ERROR", ignoreCase = true) }
        val warnings = filteredLogs.count { it.level.equals("WARNING", ignoreCase = true) }
        val infos = filteredLogs.count { it.level.equals("INFO", ignoreCase = true) }

        val grouped = filteredLogs.groupingBy { it.category.name }.eachCount()

        val maxValue = grouped.maxOfOrNull { it.value } ?: 0

        val topCategories = grouped.filter { it.value == maxValue }

        val resultCategory = when {
            topCategories.isEmpty() -> "NONE"
            topCategories.size > 1 -> "EMPATE"
            else -> topCategories.keys.first()
        }

        summary = LogSummary(
            total = filteredLogs.size,
            errorCount = errors,
            warningCount = warnings,
            infoCount = infos,
            topCategory = resultCategory
        )
    }
}