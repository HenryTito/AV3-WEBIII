package com.autobots.automanager.dto;

import java.util.HashSet;
import java.util.Set;

import com.autobots.automanager.entitades.Endereco;
import com.autobots.automanager.enumeracoes.PerfilUsuario;

import lombok.Data;

@Data
public class DtoAtualizacaoUsuario {
	private Long id;
	private String nome;
	private String nomeSocial;
	private Set<PerfilUsuario> perfis = new HashSet<>();
	private Endereco endereco;
}
