package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoCredencial;
import com.autobots.automanager.dto.DtoCadastroCredencial;
import com.autobots.automanager.entitades.Credencial;
import com.autobots.automanager.entitades.CredencialUsuarioSenha;
import com.autobots.automanager.repositorios.RepositorioCredencial;
import com.autobots.automanager.repositorios.RepositorioUsuario;

@Service
public class CredencialServico {

	@Autowired
	private RepositorioCredencial repositorioCredencial;

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	public List<Credencial> listar() {
		return repositorioCredencial.findAll();
	}

	public Optional<Credencial> obter(Long id) {
		return repositorioCredencial.findById(id);
	}

	public Optional<Credencial> cadastrar(Long idUsuario, DtoCadastroCredencial dto) {
		return repositorioUsuario.findById(idUsuario).map(usuario -> {
			CredencialUsuarioSenha credencial = new CredencialUsuarioSenha();
			credencial.setNomeUsuario(dto.getNomeUsuario());
			credencial.setSenha(dto.getSenha());
			credencial.setCriacao(dto.getCriacao() != null ? dto.getCriacao() : new Date());
			credencial.setInativo(dto.isInativo());
			Credencial salva = repositorioCredencial.save(credencial);
			usuario.getCredenciais().add(salva);
			repositorioUsuario.save(usuario);
			return salva;
		});
	}

	public Optional<Credencial> atualizar(DtoAtualizacaoCredencial dto) {
		return repositorioCredencial.findById(dto.getId()).map(credencial -> {
			if (credencial instanceof CredencialUsuarioSenha) {
				CredencialUsuarioSenha c = (CredencialUsuarioSenha) credencial;
				if (dto.getNomeUsuario() != null) c.setNomeUsuario(dto.getNomeUsuario());
				if (dto.getSenha() != null) c.setSenha(dto.getSenha());
				c.setInativo(dto.isInativo());
			}
			credencial.setUltimoAcesso(new Date());
			return repositorioCredencial.save(credencial);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioCredencial.existsById(id)) return false;
		repositorioUsuario.findAll().forEach(usuario -> {
			if (usuario.getCredenciais().removeIf(c -> c.getId().equals(id))) {
				repositorioUsuario.save(usuario);
			}
		});
		return true;
	}
}
