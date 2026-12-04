# MS-AV-03 - Sistema de Gerenciamento de Chamados (Microsservicos + Kafka)

| Servico | Porta | Papel |
|---|---|---|
| config-server | 8888 | Configuracoes centralizadas (pasta `config-repo`) |
| ticket-service | 8081 | Abre, triagem e publica na fila |
| technical-service | 8082 | Consome `chamado-tecnico` |
| financial-service | 8083 | Consome `chamado-financeiro` |

## Pre-requisitos
- JDK 17 ou superior, com a variavel `JAVA_HOME` configurada (`java -version`)
- Apache Kafka 4.x (ou Docker)
- VS Code com "Extension Pack for Java" e "REST Client"
- Internet na primeira execucao (o Maven baixa as dependencias)

## 1. Subir o Kafka (porta 9092)

### Windows (sem Docker)
Baixe o pacote binario em https://kafka.apache.org/downloads e extraia em um caminho curto, como `C:\kafka`.
Em um terminal **cmd**, dentro de `C:\kafka`:

    bin\windows\kafka-storage.bat random-uuid
    bin\windows\kafka-storage.bat format --standalone -t COLE_O_UUID -c config\server.properties
    bin\windows\kafka-server-start.bat config\server.properties

Os dois primeiros comandos so sao necessarios na primeira vez. Deixe o terminal aberto.

### Mac / Linux
    bin/kafka-storage.sh format --standalone -t "$(bin/kafka-storage.sh random-uuid)" -c config/server.properties
    bin/kafka-server-start.sh config/server.properties

### Docker (qualquer sistema)
    docker compose up -d

## 2. Subir os servicos
Abra esta pasta no VS Code e use um terminal para cada servico, **nesta ordem**
(o config-server precisa estar no ar antes dos outros).

Windows (PowerShell):

    cd config-server
    .\mvnw spring-boot:run

    cd ticket-service
    .\mvnw spring-boot:run

    cd technical-service
    .\mvnw spring-boot:run

    cd financial-service
    .\mvnw spring-boot:run

No Mac/Linux use `./mvnw spring-boot:run`.

## 3. Testar
Abra `requests.http` e execute as chamadas em ordem.

Ver as mensagens na fila (Windows, dentro de `C:\kafka`):

    bin\windows\kafka-console-consumer.bat --topic chamado-tecnico --from-beginning --bootstrap-server localhost:9092

Console H2: http://localhost:8081/h2-console (8082 e 8083 para os outros), usuario `sa`, senha vazia.

| Servico | JDBC URL |
|---|---|
| ticket | `jdbc:h2:file:./data/ticketdb` |
| technical | `jdbc:h2:file:./data/technicaldb` |
| financial | `jdbc:h2:file:./data/financialdb` |

## Problemas comuns
- `Could not resolve placeholder` ou `Connection refused ... 8888`: o config-server nao esta no ar.
- `Connection to node -1 could not be established`: o Kafka nao esta no ar.
- `Port ... was already in use`: ja existe um processo usando a porta; encerre o terminal antigo.
- Para zerar os dados: pare os servicos e apague as pastas `data`. Se o Kafka ainda tiver mensagens antigas, zere-o tambem, para os ids nao se misturarem.

## Decisoes de projeto
- Config Server no modo `native` (le a pasta local `config-repo`), sem precisar criar um repositorio git separado.
- O historico registra a abertura e o encaminhamento (ou a falha de envio) do chamado.
- O PUT altera somente os campos complementares enviados; id, nome e descricao vem da fila.
- O enunciado nao define endpoint para fechar chamados, por isso o status permanece `ABERTO`.
