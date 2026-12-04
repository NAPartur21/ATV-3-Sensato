package aula.microservicos.ticket;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {

    private final ChamadoRepository chamados;
    private final HistoricoRepository historico;
    private final ChamadoProducer producer;

    public ChamadoController(ChamadoRepository chamados, HistoricoRepository historico, ChamadoProducer producer) {
        this.chamados = chamados;
        this.historico = historico;
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<Chamado> abrir(@Valid @RequestBody ChamadoRequest request) {
        Chamado chamado = new Chamado();
        chamado.setNomeCliente(request.nomeCliente());
        chamado.setEmail(request.email());
        chamado.setTelefone(request.telefone());
        chamado.setCategoria(request.categoria());
        chamado.setDescricao(request.descricao());
        chamado.setStatus(Status.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());

        chamado = chamados.save(chamado);
        historico.save(new HistoricoChamado(chamado.getId(), "Chamado aberto"));
        producer.enviar(chamado);

        return ResponseEntity.created(URI.create("/api/chamados/" + chamado.getId())).body(chamado);
    }

    @GetMapping
    public List<Chamado> listar() {
        return chamados.findAll();
    }

    @GetMapping("/{id}")
    public Chamado consultar(@PathVariable Long id) {
        return chamados.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado nao encontrado"));
    }

    @GetMapping("/{id}/historico")
    public List<HistoricoChamado> historico(@PathVariable Long id) {
        consultar(id);
        return historico.findByChamadoIdOrderById(id);
    }
}
