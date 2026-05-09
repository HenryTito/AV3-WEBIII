package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoServico;
import com.autobots.automanager.dto.DtoCadastroServico;
import com.autobots.automanager.entitades.Servico;
import com.autobots.automanager.repositorios.RepositorioEmpresa;
import com.autobots.automanager.repositorios.RepositorioServico;

@Service
public class ServicoServico {

	@Autowired
	private RepositorioServico repositorioServico;

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	public List<Servico> listar() {
		return repositorioServico.findAll();
	}

	public Optional<Servico> obter(Long id) {
		return repositorioServico.findById(id);
	}

	public Optional<Servico> cadastrarParaEmpresa(Long idEmpresa, DtoCadastroServico dto) {
		return repositorioEmpresa.findById(idEmpresa).map(empresa -> {
			Servico servico = new Servico();
			servico.setNome(dto.getNome());
			servico.setValor(dto.getValor());
			servico.setDescricao(dto.getDescricao());
			Servico salvo = repositorioServico.save(servico);
			empresa.getServicos().add(salvo);
			repositorioEmpresa.save(empresa);
			return salvo;
		});
	}

	public Optional<Servico> atualizar(DtoAtualizacaoServico dto) {
		return repositorioServico.findById(dto.getId()).map(servico -> {
			if (dto.getNome() != null) servico.setNome(dto.getNome());
			if (dto.getDescricao() != null) servico.setDescricao(dto.getDescricao());
			servico.setValor(dto.getValor());
			return repositorioServico.save(servico);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioServico.existsById(id)) return false;
		repositorioEmpresa.findAll().forEach(empresa -> {
			if (empresa.getServicos().removeIf(s -> s.getId().equals(id))) {
				repositorioEmpresa.save(empresa);
			}
		});
		repositorioServico.deleteById(id);
		return true;
	}
}
