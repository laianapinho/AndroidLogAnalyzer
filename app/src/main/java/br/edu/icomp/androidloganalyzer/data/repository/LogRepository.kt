package br.edu.icomp.androidloganalyzer.data.repository

import br.edu.icomp.androidloganalyzer.domain.classifier.LogClassifier
import br.edu.icomp.androidloganalyzer.domain.insight.LogInsightGenerator
import br.edu.icomp.androidloganalyzer.domain.model.LogEntry

class LogRepository {

    fun getLogs(): List<LogEntry> {
        val rawLogs = listOf(
            RawLogEntry(1, "10:15:23", "ERROR", "AndroidRuntime", "FATAL EXCEPTION: main"),
            RawLogEntry(2, "10:16:02", "WARNING", "Network", "Unable to resolve host api.server.com"),
            RawLogEntry(3, "10:17:11", "ERROR", "MyActivity", "java.lang.NullPointerException"),
            RawLogEntry(4, "10:18:40", "WARNING", "System", "Permission denied while accessing resource"),
            RawLogEntry(5, "10:20:05", "INFO", "Renderer", "Skipped 45 frames")
        )

        return rawLogs.map { raw ->
            val category = LogClassifier.classify(raw.message)
            val insight = LogInsightGenerator.generate(raw.message, category)

            LogEntry(
                id = raw.id,
                timestamp = raw.timestamp,
                level = raw.level,
                tag = raw.tag,
                message = raw.message,
                category = category,
                insight = insight
            )
        }
    }
}

data class RawLogEntry(
    val id: Int,
    val timestamp: String,
    val level: String,
    val tag: String,
    val message: String
)