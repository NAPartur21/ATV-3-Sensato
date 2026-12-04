package aula.microservicos.financial;

import java.math.BigDecimal;
import java.time.LocalDate;

// Campos complementares do chamado (o que nao for enviado permanece como estava)
public record AtualizacaoRequest(
        String numeroFatura,
        BigDecimal valorFatura,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        FormaPagamento formaPagamento) {
}
