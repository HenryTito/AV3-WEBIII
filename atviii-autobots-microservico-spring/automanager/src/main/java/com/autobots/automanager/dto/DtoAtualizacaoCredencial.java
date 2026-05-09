package com.autobots.automanager.dto;

import lombok.Data;

@Data
public class DtoAtualizacaoCredencial {
	private Long id;
	private String nomeUsuario;
	private String senha;
	private boolean inativo;
}
