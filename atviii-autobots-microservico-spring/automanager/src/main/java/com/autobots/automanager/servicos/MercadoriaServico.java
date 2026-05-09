package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoMercadoria;
import com.autobots.automanager.dto.DtoCadastroMercadoria;
import com.autobots.automanager.entitades.Mercadoria;
import com.autobots.automanager.repositorios.RepositorioEmpresa;
import com.autobots.automanager.repositorios.RepositorioMercadoria;

@Service
public class MercadoriaServico {

	@Autowired
	private RepositorioMercadoria repositorioMercadoria;

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	public List<Mercadoria> listar() {
		return repositorioMercadoria.findAll();
	}

	public Optional<Mercadoria> obter(Long id) {
		return repositorioMercadoria.findById(id);
	}

	public Optional<Mercadoria> cadastrarParaEmpresa(Long idEmpresa, DtoCadastroMercadoria dto) {
		return repositorioEmpresa.findById(idEmpresa).map(empresa -> {
			Mercadoria mercadoria = construir(dto);
			Mercadoria salva = repositorioMercadoria.save(mercadoria);
			empresa.getMercadorias().add(salva);
			repositorioEmpresa.save(empresa);
			return salva;
		});
	}

	private Mercadoria construir(DtoCadastroMercadoria dto) {
		Mercadoria mercadoria = new Mercadoria();
		mercadoria.setNome(dto.getNome());
		mercadoria.setValidade(dto.getValidade());
		mercadoria.setFabricao(dto.getFabricao());
		mercadoria.setCadastro(new Date());
		mercadoria.setQuantidade(dto.getQuantidade());
		mercadoria.setValor(dto.getValor());
		mercadoria.setDescricao(dto.getDescricao());
		return mercadoria;
	}

	public Optional<Mercadoria> atualizar(DtoAtualizacaoMercadoria dto) {
		return repositorioMercadoria.findById(dto.getId()).map(mercadoria -> {
			if (dto.getNome() != null) mercadoria.setNome(dto.getNome());
			if (dto.getValidade() != null) mercadoria.setValidade(dto.getValidade());
			if (dto.getDescricao() != null) mercadoria.setDescricao(dto.getDescricao());
			mercadoria.setQuantidade(dto.getQuantidade());
			mercadoria.setValor(dto.getValor());
			return repositorioMercadoria.save(mercadoria);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioMercadoria.existsById(id)) return false;
		repositorioEmpresa.findAll().forEach(empresa -> {
			if (empresa.getMercadorias().removeIf(m -> m.getId().equals(id))) {
				repositorioEmpresa.save(empresa);
			}
		});
		repositorioMercadoria.deleteById(id);
		return true;
	}
}
