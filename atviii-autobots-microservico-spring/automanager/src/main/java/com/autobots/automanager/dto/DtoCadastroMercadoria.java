package com.autobots.automanager.dto;

import java.util.Date;

import lombok.Data;

@Data
public class DtoCadastroMercadoria {
	private Date validade;
	private Date fabricao;
	private String nome;
	private long quantidade;
	private double valor;
	private String descricao;
}
