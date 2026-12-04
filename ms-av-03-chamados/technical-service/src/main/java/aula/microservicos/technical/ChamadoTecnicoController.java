package aula.microservicos.technical;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/chamados/tecnico")
public class ChamadoTecnicoController {

    private final ChamadoTecnicoRepository repository;

    public ChamadoTecnicoController(ChamadoTecnicoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ChamadoTecnico> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ChamadoTecnico consultar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado nao encontrado"));
    }

    @PutMapping("/{id}")
    public ChamadoTecnico atualizar(@PathVariable Long id, @RequestBody AtualizacaoRequest request) {
        ChamadoTecnico chamado = consultar(id);
        if (request.tipoConexao() != null) {
            chamado.setTipoConexao(request.tipoConexao());
        }
        if (request.velocidadeContratada() != null) {
            chamado.setVelocidadeContratada(request.velocidadeContratada());
        }
        if (request.velocidadeInformada() != null) {
            chamado.setVelocidadeInformada(request.velocidadeInformada());
        }
        if (request.possuiSinal() != null) {
            chamado.setPossuiSinal(request.possuiSinal());
        }
        if (request.enderecoInstalacao() != null) {
            chamado.setEnderecoInstalacao(request.enderecoInstalacao());
        }
        if (request.necessitaVisita() != null) {
            chamado.setNecessitaVisita(request.necessitaVisita());
        }
        return repository.save(chamado);
    }
}
