package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoUsuario;
import com.autobots.automanager.dto.DtoCadastroUsuario;
import com.autobots.automanager.entitades.Empresa;
import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.repositorios.RepositorioEmpresa;
import com.autobots.automanager.repositorios.RepositorioUsuario;

@Service
public class UsuarioServico {

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	public List<Usuario> listar() {
		return repositorioUsuario.findAll();
	}

	public Optional<Usuario> obter(Long id) {
		return repositorioUsuario.findById(id);
	}

	public Optional<Usuario> cadastrar(Long idEmpresa, DtoCadastroUsuario dto) {
		return repositorioEmpresa.findById(idEmpresa).map(empresa -> {
			Usuario usuario = new Usuario();
			usuario.setNome(dto.getNome());
			usuario.setNomeSocial(dto.getNomeSocial());
			if (dto.getPerfis() != null) usuario.getPerfis().addAll(dto.getPerfis());
			if (dto.getTelefones() != null) usuario.getTelefones().addAll(dto.getTelefones());
			usuario.setEndereco(dto.getEndereco());
			if (dto.getDocumentos() != null) usuario.getDocumentos().addAll(dto.getDocumentos());
			if (dto.getEmails() != null) usuario.getEmails().addAll(dto.getEmails());
			if (dto.getCredenciais() != null) usuario.getCredenciais().addAll(dto.getCredenciais());
			Usuario salvo = repositorioUsuario.save(usuario);
			empresa.getUsuarios().add(salvo);
			repositorioEmpresa.save(empresa);
			return salvo;
		});
	}

	public Optional<Usuario> atualizar(DtoAtualizacaoUsuario dto) {
		return repositorioUsuario.findById(dto.getId()).map(usuario -> {
			if (dto.getNome() != null) usuario.setNome(dto.getNome());
			if (dto.getNomeSocial() != null) usuario.setNomeSocial(dto.getNomeSocial());
			if (dto.getPerfis() != null && !dto.getPerfis().isEmpty()) {
				usuario.getPerfis().clear();
				usuario.getPerfis().addAll(dto.getPerfis());
			}
			if (dto.getEndereco() != null) usuario.setEndereco(dto.getEndereco());
			return repositorioUsuario.save(usuario);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioUsuario.existsById(id)) return false;
		List<Empresa> empresas = repositorioEmpresa.findAll();
		for (Empresa empresa : empresas) {
			empresa.getUsuarios().removeIf(u -> u.getId().equals(id));
			repositorioEmpresa.save(empresa);
		}
		repositorioUsuario.deleteById(id);
		return true;
	}
}
