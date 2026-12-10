package br.com.suporte.chamados.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import br.com.suporte.chamados.model.Chamado;
import br.com.suporte.chamados.model.Prioridade;
import br.com.suporte.chamados.model.ResumoChamados;
import br.com.suporte.chamados.model.Status;
import br.com.suporte.chamados.repository.ChamadoRepository;
import br.com.suporte.chamados.dto.ChamadoSaidaDTO;
import br.com.suporte.chamados.dto.ChamadoEntradaDTO;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoRepository chamadoRepository;

    public ChamadoController(ChamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }

    private Chamado obter(Integer id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
    }
    


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChamadoSaidaDTO criarChamado(@RequestBody ChamadoEntradaDTO chamado) {
        Chamado novoChamado = new Chamado(
            chamado.titulo(),
            chamado.solicitante(),
            chamado.setor(),
            chamado.prioridade(),
            chamado.status()
        );
        return ChamadoSaidaDTO.de(chamadoRepository.save(novoChamado));
    }

    @GetMapping
    public List<ChamadoSaidaDTO> listarChamados() {
        return chamadoRepository.findAll().stream()
                .map(ChamadoSaidaDTO::de)
                .toList();
    }


@GetMapping("/{id}")
public ChamadoSaidaDTO consultarChamadoPorId(@PathVariable Integer id) {
    return ChamadoSaidaDTO.de(obter(id));
}

@GetMapping("/resumo")
public ResumoChamados listarChamadoPorStatus() {
    return new ResumoChamados(
        (int) chamadoRepository.countByStatus(Status.ABERTO),
        (int) chamadoRepository.countByStatus(Status.EM_ANDAMENTO),
        (int) chamadoRepository.countByStatus(Status.RESOLVIDO),
        (int) chamadoRepository.count()
    );
}

@GetMapping("/setor")
public List<ChamadoSaidaDTO> filtrarPorSetor(@RequestParam("nome") String nome) {
    return chamadoRepository.findBySetorIgnoreCase(nome).stream()
            .map(ChamadoSaidaDTO::de)
            .toList();
}

@GetMapping("/prioridade")
public List<ChamadoSaidaDTO> filtrarPorPrioridade(@RequestParam("nivel") String nivel) {
    return chamadoRepository.findByPrioridade(Prioridade.valueOf(nivel.toUpperCase())).stream()
            .map(ChamadoSaidaDTO::de)
            .toList();
}

@GetMapping("/busca")
public List<ChamadoSaidaDTO> buscarPorTitulo(@RequestParam("texto") String texto) {
    return chamadoRepository.findByTituloContainingIgnoreCase(texto).stream()
            .map(ChamadoSaidaDTO::de)
            .toList();
}

@GetMapping("/criticos")
public List<ChamadoSaidaDTO> listarCriticos() {
    return chamadoRepository.findByPrioridadeAndStatusNot(Prioridade.ALTA, Status.RESOLVIDO).stream()
            .map(ChamadoSaidaDTO::de)
            .toList();
}

@PutMapping("/{id}")
public ChamadoSaidaDTO atualizarChamado(@PathVariable Integer id, @RequestBody ChamadoEntradaDTO dados) {
    Chamado chamado = obter(id);
    chamado.setTitulo(dados.titulo());
    chamado.setSolicitante(dados.solicitante());
    chamado.setSetor(dados.setor());
    chamado.setPrioridade(dados.prioridade());
    chamado.setStatus(dados.status());
    return ChamadoSaidaDTO.de(chamadoRepository.save(chamado));
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> excluirChamado(@PathVariable Integer id) {
    chamadoRepository.delete(obter(id));
    return ResponseEntity.noContent().build();
}
}
