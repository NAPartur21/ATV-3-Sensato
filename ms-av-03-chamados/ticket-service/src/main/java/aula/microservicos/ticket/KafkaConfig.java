package aula.microservicos.ticket;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic topicoTecnico(@Value("${topic.chamado.tecnico}") String nome) {
        return TopicBuilder.name(nome).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic topicoFinanceiro(@Value("${topic.chamado.financeiro}") String nome) {
        return TopicBuilder.name(nome).partitions(1).replicas(1).build();
    }
}
