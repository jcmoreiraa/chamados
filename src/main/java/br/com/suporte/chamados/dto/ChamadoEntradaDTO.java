package br.com.suporte.chamados.dto;

import br.com.suporte.chamados.model.Prioridade;
import br.com.suporte.chamados.model.Status;

public record ChamadoEntradaDTO(String titulo, String solicitante, String setor, Prioridade prioridade, Status status) {}
