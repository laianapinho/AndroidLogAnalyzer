package br.edu.icomp.androidloganalyzer.domain.classifier

import br.edu.icomp.androidloganalyzer.domain.model.LogCategory

object LogClassifier {

    fun classify(message: String): LogCategory {
        val msg = message.lowercase()

        return when {
            msg.contains("fatal exception") -> LogCategory.CRASH

            msg.contains("unknownhostexception") ||
                    msg.contains("timeout") ||
                    msg.contains("unable to resolve host") -> LogCategory.NETWORK

            msg.contains("nullpointerexception") ||
                    msg.contains("illegalstateexception") -> LogCategory.EXCEPTION

            msg.contains("permission denied") ||
                    msg.contains("securityexception") -> LogCategory.PERMISSION

            msg.contains("view") ||
                    msg.contains("ui") ||
                    msg.contains("render") -> LogCategory.UI

            msg.contains("sqlite") ||
                    msg.contains("database") -> LogCategory.DATABASE

            else -> LogCategory.UNKNOWN
        }
    }
}