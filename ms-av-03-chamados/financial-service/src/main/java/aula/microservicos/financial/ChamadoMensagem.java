package aula.microservicos.financial;

// Mesmo formato da mensagem publicada pelo ticket-service
public record ChamadoMensagem(Long id, String nomeCliente, String descricao) {
}
