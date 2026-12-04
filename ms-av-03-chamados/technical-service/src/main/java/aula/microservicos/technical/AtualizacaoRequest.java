package aula.microservicos.technical;

// Campos complementares do chamado (o que nao for enviado permanece como estava)
public record AtualizacaoRequest(
        TipoConexao tipoConexao,
        Integer velocidadeContratada,
        Integer velocidadeInformada,
        Boolean possuiSinal,
        String enderecoInstalacao,
        Boolean necessitaVisita) {
}
