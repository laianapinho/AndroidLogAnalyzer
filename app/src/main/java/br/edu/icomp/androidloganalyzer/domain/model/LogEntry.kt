package br.edu.icomp.androidloganalyzer.domain.model

data class LogEntry(
    val id: Int,
    val timestamp: String,
    val level: String,
    val tag: String,
    val message: String,
    val category: LogCategory,
    val insight: LogInsight
)