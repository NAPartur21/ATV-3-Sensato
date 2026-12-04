package aula.microservicos.financial;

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
@RequestMapping("/api/chamados/financeiro")
public class ChamadoFinanceiroController {

    private final ChamadoFinanceiroRepository repository;

    public ChamadoFinanceiroController(ChamadoFinanceiroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ChamadoFinanceiro> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ChamadoFinanceiro consultar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado nao encontrado"));
    }

    @PutMapping("/{id}")
    public ChamadoFinanceiro atualizar(@PathVariable Long id, @RequestBody AtualizacaoRequest request) {
        ChamadoFinanceiro chamado = consultar(id);
        if (request.numeroFatura() != null) {
            chamado.setNumeroFatura(request.numeroFatura());
        }
        if (request.valorFatura() != null) {
            chamado.setValorFatura(request.valorFatura());
        }
        if (request.dataVencimento() != null) {
            chamado.setDataVencimento(request.dataVencimento());
        }
        if (request.dataPagamento() != null) {
            chamado.setDataPagamento(request.dataPagamento());
        }
        if (request.formaPagamento() != null) {
            chamado.setFormaPagamento(request.formaPagamento());
        }
        return repository.save(chamado);
    }
}
