package aula.microservicos.financial;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ChamadoFinanceiroConsumer {

    private static final Logger log = LoggerFactory.getLogger(ChamadoFinanceiroConsumer.class);

    private final ChamadoFinanceiroRepository repository;

    public ChamadoFinanceiroConsumer(ChamadoFinanceiroRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${topic.chamado.financeiro}")
    public void consumir(ChamadoMensagem mensagem) {
        log.info("Mensagem recebida: {}", mensagem);

        // Se o Kafka reentregar a mensagem, nao apaga o que ja foi preenchido
        if (repository.existsById(mensagem.id())) {
            log.info("Chamado {} ja registrado, mensagem ignorada", mensagem.id());
            return;
        }

        repository.save(new ChamadoFinanceiro(mensagem.id(), mensagem.nomeCliente(), mensagem.descricao()));
        log.info("Chamado {} encaminhado para a equipe financeira (simulacao)", mensagem.id());
    }
}
