package br.edu.icomp.androidloganalyzer.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import br.edu.icomp.androidloganalyzer.data.repository.LogRepository
import br.edu.icomp.androidloganalyzer.domain.model.LogEntry

class LogViewModel : ViewModel() {

    private val repository = LogRepository()

    var logs by mutableStateOf<List<LogEntry>>(emptyList())
        private set

    init {
        loadLogs()
    }

    private fun loadLogs() {
        logs = repository.getLogs()
    }
}