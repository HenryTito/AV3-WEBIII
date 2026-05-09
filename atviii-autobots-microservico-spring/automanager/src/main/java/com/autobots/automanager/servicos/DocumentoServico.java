package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoDocumento;
import com.autobots.automanager.dto.DtoCadastroDocumento;
import com.autobots.automanager.entitades.Documento;
import com.autobots.automanager.repositorios.RepositorioDocumento;
import com.autobots.automanager.repositorios.RepositorioUsuario;

@Service
public class DocumentoServico {

	@Autowired
	private RepositorioDocumento repositorioDocumento;

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	public List<Documento> listar() {
		return repositorioDocumento.findAll();
	}

	public Optional<Documento> obter(Long id) {
		return repositorioDocumento.findById(id);
	}

	public Optional<Documento> cadastrar(Long idUsuario, DtoCadastroDocumento dto) {
		return repositorioUsuario.findById(idUsuario).map(usuario -> {
			Documento documento = new Documento();
			documento.setTipo(dto.getTipo());
			documento.setDataEmissao(dto.getDataEmissao());
			documento.setNumero(dto.getNumero());
			Documento salvo = repositorioDocumento.save(documento);
			usuario.getDocumentos().add(salvo);
			repositorioUsuario.save(usuario);
			return salvo;
		});
	}

	public Optional<Documento> atualizar(DtoAtualizacaoDocumento dto) {
		return repositorioDocumento.findById(dto.getId()).map(documento -> {
			if (dto.getTipo() != null) documento.setTipo(dto.getTipo());
			if (dto.getDataEmissao() != null) documento.setDataEmissao(dto.getDataEmissao());
			if (dto.getNumero() != null) documento.setNumero(dto.getNumero());
			return repositorioDocumento.save(documento);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioDocumento.existsById(id)) return false;
		repositorioUsuario.findAll().forEach(usuario -> {
			if (usuario.getDocumentos().removeIf(d -> d.getId().equals(id))) {
				repositorioUsuario.save(usuario);
			}
		});
		return true;
	}
}
