package com.autobots.automanager.dto;

import java.util.HashSet;
import java.util.Set;

import com.autobots.automanager.entitades.Endereco;
import com.autobots.automanager.entitades.Telefone;

import lombok.Data;

@Data
public class DtoCadastroEmpresa {
	private String razaoSocial;
	private String nomeFantasia;
	private Endereco endereco;
	private Set<Telefone> telefones = new HashSet<>();
}
