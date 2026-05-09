package com.autobots.automanager.dto;

import java.util.HashSet;
import java.util.Set;

import com.autobots.automanager.entitades.CredencialUsuarioSenha;
import com.autobots.automanager.entitades.Documento;
import com.autobots.automanager.entitades.Email;
import com.autobots.automanager.entitades.Endereco;
import com.autobots.automanager.entitades.Telefone;
import com.autobots.automanager.enumeracoes.PerfilUsuario;

import lombok.Data;

@Data
public class DtoCadastroUsuario {
	private String nome;
	private String nomeSocial;
	private Set<PerfilUsuario> perfis = new HashSet<>();
	private Set<Telefone> telefones = new HashSet<>();
	private Endereco endereco;
	private Set<Documento> documentos = new HashSet<>();
	private Set<Email> emails = new HashSet<>();
	private Set<CredencialUsuarioSenha> credenciais = new HashSet<>();
}
