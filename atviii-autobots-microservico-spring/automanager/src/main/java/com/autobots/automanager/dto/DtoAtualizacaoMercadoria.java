package com.autobots.automanager.dto;

import java.util.Date;

import lombok.Data;

@Data
public class DtoAtualizacaoMercadoria {
	private Long id;
	private String nome;
	private long quantidade;
	private double valor;
	private String descricao;
	private Date validade;
}
