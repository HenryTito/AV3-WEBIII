package com.autobots.automanager.dto;

import lombok.Data;

@Data
public class DtoAtualizacaoVenda {
	private Long id;
	private String identificacao;
	private Long clienteId;
	private Long funcionarioId;
	private Long veiculoId;
}
