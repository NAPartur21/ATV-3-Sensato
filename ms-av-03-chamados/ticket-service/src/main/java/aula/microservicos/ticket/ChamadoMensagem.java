package aula.microservicos.ticket;

// Mensagem enviada para a fila: somente id, nome do cliente e descricao
public record ChamadoMensagem(Long id, String nomeCliente, String descricao) {
}
