package br.edu.icomp.androidloganalyzer.domain.insight

import br.edu.icomp.androidloganalyzer.domain.model.LogCategory
import br.edu.icomp.androidloganalyzer.domain.model.LogInsight

object LogInsightGenerator {

    fun generate(message: String, category: LogCategory): LogInsight {
        val msg = message.lowercase()

        return when (category) {
            LogCategory.CRASH -> LogInsight(
                summary = "O aplicativo encontrou uma falha crítica e foi interrompido.",
                possibleCause = "Uma exceção fatal ocorreu durante a execução principal.",
                nextStep = "Verificar stack trace, Activity afetada e o ponto exato da falha."
            )

            LogCategory.NETWORK -> {
                if (msg.contains("unable to resolve host")) {
                    LogInsight(
                        summary = "Falha ao localizar o servidor na rede.",
                        possibleCause = "Problema de DNS, internet indisponível ou endereço incorreto.",
                        nextStep = "Verificar conexão com a internet, URL e disponibilidade do servidor."
                    )
                } else {
                    LogInsight(
                        summary = "Ocorreu uma falha de comunicação em rede.",
                        possibleCause = "Conexão instável, timeout ou indisponibilidade do serviço.",
                        nextStep = "Verificar conectividade, endpoint e tempo limite configurado."
                    )
                }
            }

            LogCategory.EXCEPTION -> {
                if (msg.contains("nullpointerexception")) {
                    LogInsight(
                        summary = "O código tentou acessar um objeto nulo.",
                        possibleCause = "Alguma variável ou retorno esperado não foi inicializado.",
                        nextStep = "Revisar os objetos usados nessa rotina e adicionar validações nulas."
                    )
                } else {
                    LogInsight(
                        summary = "Foi encontrada uma exceção durante a execução.",
                        possibleCause = "Estado inesperado, dado inválido ou fluxo mal controlado.",
                        nextStep = "Revisar a lógica da função e o contexto em que a exceção ocorreu."
                    )
                }
            }

            LogCategory.PERMISSION -> LogInsight(
                summary = "O app tentou acessar um recurso sem permissão adequada.",
                possibleCause = "Permissão ausente no Manifest ou não concedida em tempo de execução.",
                nextStep = "Validar permissões declaradas e solicitar permissão ao usuário, se necessário."
            )

            LogCategory.UI -> LogInsight(
                summary = "Foi identificado um possível problema relacionado à interface.",
                possibleCause = "Renderização pesada, atualização incorreta da UI ou componente mal configurado.",
                nextStep = "Inspecionar a thread principal, componentes visuais e operações pesadas na interface."
            )

            LogCategory.DATABASE -> LogInsight(
                summary = "Foi identificado um problema relacionado ao banco de dados.",
                possibleCause = "Consulta inválida, estrutura inconsistente ou erro de acesso ao banco.",
                nextStep = "Revisar queries, entidades, migrations e abertura do banco."
            )

            LogCategory.UNKNOWN -> LogInsight(
                summary = "O log não pôde ser classificado com clareza.",
                possibleCause = "A mensagem não corresponde às regras atuais de análise.",
                nextStep = "Inspecionar manualmente o conteúdo do log e expandir as regras do analisador."
            )
        }
    }
}