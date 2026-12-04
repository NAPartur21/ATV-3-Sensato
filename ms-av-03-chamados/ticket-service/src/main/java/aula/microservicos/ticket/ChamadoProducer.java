package aula.microservicos.ticket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ChamadoProducer {

    private static final Logger log = LoggerFactory.getLogger(ChamadoProducer.class);

    private final KafkaTemplate<String, ChamadoMensagem> kafkaTemplate;
    private final HistoricoRepository historico;
    private final String topicoTecnico;
    private final String topicoFinanceiro;

    public ChamadoProducer(KafkaTemplate<String, ChamadoMensagem> kafkaTemplate,
            HistoricoRepository historico,
            @Value("${topic.chamado.tecnico}") String topicoTecnico,
            @Value("${topic.chamado.financeiro}") String topicoFinanceiro) {
        this.kafkaTemplate = kafkaTemplate;
        this.historico = historico;
        this.topicoTecnico = topicoTecnico;
        this.topicoFinanceiro = topicoFinanceiro;
    }

    // Triagem: a categoria define a fila de destino
    public void enviar(Chamado chamado) {
        String topico = chamado.getCategoria() == Categoria.TECNICO ? topicoTecnico : topicoFinanceiro;
        ChamadoMensagem mensagem = new ChamadoMensagem(
                chamado.getId(), chamado.getNomeCliente(), chamado.getDescricao());
        try {
            kafkaTemplate.send(topico, String.valueOf(chamado.getId()), mensagem)
                    .whenComplete((resultado, erro) -> registrar(chamado.getId(), topico, erro));
        } catch (RuntimeException erro) {
            registrar(chamado.getId(), topico, erro);
        }
    }

    private void registrar(Long id, String topico, Throwable erro) {
        if (erro == null) {
            log.info("Chamado {} enviado para a fila {}", id, topico);
            historico.save(new HistoricoChamado(id, "Chamado encaminhado para a fila " + topico));
        } else {
            log.error("Erro ao enviar o chamado {} para a fila {}", id, topico, erro);
            historico.save(new HistoricoChamado(id, "Falha ao encaminhar para a fila " + topico));
        }
    }
}
