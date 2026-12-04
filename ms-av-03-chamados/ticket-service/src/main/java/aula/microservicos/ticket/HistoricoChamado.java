package aula.microservicos.ticket;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "historico_chamados")
public class HistoricoChamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long chamadoId;

    private String evento;

    private LocalDateTime dataEvento;

    protected HistoricoChamado() {
    }

    public HistoricoChamado(Long chamadoId, String evento) {
        this.chamadoId = chamadoId;
        this.evento = evento;
        this.dataEvento = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getChamadoId() {
        return chamadoId;
    }

    public String getEvento() {
        return evento;
    }

    public LocalDateTime getDataEvento() {
        return dataEvento;
    }
}
