package br.edu.icomp.androidloganalyzer.presentation.viewmodel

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