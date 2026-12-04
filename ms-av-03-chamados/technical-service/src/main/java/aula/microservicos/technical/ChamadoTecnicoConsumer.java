package aula.microservicos.technical;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ChamadoTecnicoConsumer {

    private static final Logger log = LoggerFactory.getLogger(ChamadoTecnicoConsumer.class);

    private final ChamadoTecnicoRepository repository;

    public ChamadoTecnicoConsumer(ChamadoTecnicoRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${topic.chamado.tecnico}")
    public void consumir(ChamadoMensagem mensagem) {
        log.info("Mensagem recebida: {}", mensagem);

        // Se o Kafka reentregar a mensagem, nao apaga o que ja foi preenchido
        if (repository.existsById(mensagem.id())) {
            log.info("Chamado {} ja registrado, mensagem ignorada", mensagem.id());
            return;
        }

        repository.save(new ChamadoTecnico(mensagem.id(), mensagem.nomeCliente(), mensagem.descricao()));
        log.info("Chamado {} encaminhado para a equipe tecnica (simulacao)", mensagem.id());
    }
}
