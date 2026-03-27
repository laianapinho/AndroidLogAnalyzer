package br.edu.icomp.androidloganalyzer.domain.model

data class LogInsight(
    val summary: String,
    val possibleCause: String,
    val nextStep: String
)