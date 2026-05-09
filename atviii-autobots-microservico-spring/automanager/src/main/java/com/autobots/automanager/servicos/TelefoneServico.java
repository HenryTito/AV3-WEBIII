package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoTelefone;
import com.autobots.automanager.dto.DtoCadastroTelefone;
import com.autobots.automanager.entitades.Telefone;
import com.autobots.automanager.repositorios.RepositorioEmpresa;
import com.autobots.automanager.repositorios.RepositorioTelefone;
import com.autobots.automanager.repositorios.RepositorioUsuario;

@Service
public class TelefoneServico {

	@Autowired
	private RepositorioTelefone repositorioTelefone;

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	public List<Telefone> listar() {
		return repositorioTelefone.findAll();
	}

	public Optional<Telefone> obter(Long id) {
		return repositorioTelefone.findById(id);
	}

	public Optional<Telefone> cadastrarParaUsuario(Long idUsuario, DtoCadastroTelefone dto) {
		return repositorioUsuario.findById(idUsuario).map(usuario -> {
			Telefone telefone = construir(dto);
			Telefone salvo = repositorioTelefone.save(telefone);
			usuario.getTelefones().add(salvo);
			repositorioUsuario.save(usuario);
			return salvo;
		});
	}

	public Optional<Telefone> cadastrarParaEmpresa(Long idEmpresa, DtoCadastroTelefone dto) {
		return repositorioEmpresa.findById(idEmpresa).map(empresa -> {
			Telefone telefone = construir(dto);
			Telefone salvo = repositorioTelefone.save(telefone);
			empresa.getTelefones().add(salvo);
			repositorioEmpresa.save(empresa);
			return salvo;
		});
	}

	private Telefone construir(DtoCadastroTelefone dto) {
		Telefone telefone = new Telefone();
		telefone.setDdd(dto.getDdd());
		telefone.setNumero(dto.getNumero());
		return telefone;
	}

	public Optional<Telefone> atualizar(DtoAtualizacaoTelefone dto) {
		return repositorioTelefone.findById(dto.getId()).map(telefone -> {
			if (dto.getDdd() != null) telefone.setDdd(dto.getDdd());
			if (dto.getNumero() != null) telefone.setNumero(dto.getNumero());
			return repositorioTelefone.save(telefone);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioTelefone.existsById(id)) return false;
		repositorioUsuario.findAll().forEach(usuario -> {
			if (usuario.getTelefones().removeIf(t -> t.getId().equals(id))) {
				repositorioUsuario.save(usuario);
			}
		});
		repositorioEmpresa.findAll().forEach(empresa -> {
			if (empresa.getTelefones().removeIf(t -> t.getId().equals(id))) {
				repositorioEmpresa.save(empresa);
			}
		});
		return true;
	}
}
