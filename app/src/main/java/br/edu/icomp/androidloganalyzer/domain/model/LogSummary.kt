package br.edu.icomp.androidloganalyzer.domain.model

data class LogSummary(
    val total: Int,
    val errorCount: Int,
    val warningCount: Int,
    val infoCount: Int,
    val topCategory: String
)