package com.autobots.automanager.dto;

import java.util.Date;

import lombok.Data;

@Data
public class DtoCadastroCredencial {
	private String nomeUsuario;
	private String senha;
	private Date criacao;
	private boolean inativo;
}
