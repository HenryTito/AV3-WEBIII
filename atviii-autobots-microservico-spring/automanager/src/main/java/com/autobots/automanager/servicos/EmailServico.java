package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoEmail;
import com.autobots.automanager.dto.DtoCadastroEmail;
import com.autobots.automanager.entitades.Email;
import com.autobots.automanager.repositorios.RepositorioEmail;
import com.autobots.automanager.repositorios.RepositorioUsuario;

@Service
public class EmailServico {

	@Autowired
	private RepositorioEmail repositorioEmail;

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	public List<Email> listar() {
		return repositorioEmail.findAll();
	}

	public Optional<Email> obter(Long id) {
		return repositorioEmail.findById(id);
	}

	public Optional<Email> cadastrar(Long idUsuario, DtoCadastroEmail dto) {
		return repositorioUsuario.findById(idUsuario).map(usuario -> {
			Email email = new Email();
			email.setEndereco(dto.getEndereco());
			Email salvo = repositorioEmail.save(email);
			usuario.getEmails().add(salvo);
			repositorioUsuario.save(usuario);
			return salvo;
		});
	}

	public Optional<Email> atualizar(DtoAtualizacaoEmail dto) {
		return repositorioEmail.findById(dto.getId()).map(email -> {
			if (dto.getEndereco() != null) email.setEndereco(dto.getEndereco());
			return repositorioEmail.save(email);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioEmail.existsById(id)) return false;
		repositorioUsuario.findAll().forEach(usuario -> {
			if (usuario.getEmails().removeIf(e -> e.getId().equals(id))) {
				repositorioUsuario.save(usuario);
			}
		});
		return true;
	}
}
