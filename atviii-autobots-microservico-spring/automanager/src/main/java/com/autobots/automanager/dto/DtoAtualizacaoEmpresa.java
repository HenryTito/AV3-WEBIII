package com.autobots.automanager.dto;

import com.autobots.automanager.entitades.Endereco;

import lombok.Data;

@Data
public class DtoAtualizacaoEmpresa {
	private Long id;
	private String razaoSocial;
	private String nomeFantasia;
	private Endereco endereco;
}
