package br.com.suporte.chamados.dto;

import br.com.suporte.chamados.model.Chamado;
import br.com.suporte.chamados.model.Prioridade;
import br.com.suporte.chamados.model.Status;

public record ChamadoSaidaDTO(Integer id, String titulo, String solicitante, String setor, Prioridade prioridade, Status status) {
public static ChamadoSaidaDTO de(Chamado chamado) {
    return new ChamadoSaidaDTO(
        chamado.getId(),
        chamado.getTitulo(),
        chamado.getSolicitante(),
        chamado.getSetor(),
        chamado.getPrioridade(),
        chamado.getStatus()
    );
}
}