package aula.microservicos.ticket;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Dados que o cliente envia; id, status e dataAbertura sao gerados pelo servico
public record ChamadoRequest(
        @NotBlank String nomeCliente,
        @NotBlank @Email String email,
        @NotBlank String telefone,
        @NotNull Categoria categoria,
        @NotBlank @Size(max = 1000) String descricao) {
}
