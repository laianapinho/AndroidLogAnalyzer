package br.edu.icomp.androidloganalyzer.data.repository

import br.edu.icomp.androidloganalyzer.domain.model.LogEntry


class LogRepository {

    fun getLogs(): List<LogEntry> {
        return listOf(
            LogEntry(
                id = 1,
                timestamp = "10:15:23",
                level = "ERROR",
                tag = "AndroidRuntime",
                message = "FATAL EXCEPTION: main"
            ),
            LogEntry(
                id = 2,
                timestamp = "10:16:02",
                level = "WARNING",
                tag = "Network",
                message = "Unable to resolve host api.server.com"
            ),
            LogEntry(
                id = 3,
                timestamp = "10:17:11",
                level = "ERROR",
                tag = "MyActivity",
                message = "java.lang.NullPointerException"
            ),
            LogEntry(
                id = 4,
                timestamp = "10:18:40",
                level = "WARNING",
                tag = "System",
                message = "Permission denied while accessing resource"
            )
        )
    }
}