package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.autobots.automanager.dto.DtoAtualizacaoVenda;
import com.autobots.automanager.dto.DtoCadastroVenda;
import com.autobots.automanager.entitades.Empresa;
import com.autobots.automanager.entitades.Mercadoria;
import com.autobots.automanager.entitades.Servico;
import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.entitades.Venda;
import com.autobots.automanager.repositorios.RepositorioEmpresa;
import com.autobots.automanager.repositorios.RepositorioMercadoria;
import com.autobots.automanager.repositorios.RepositorioServico;
import com.autobots.automanager.repositorios.RepositorioUsuario;
import com.autobots.automanager.repositorios.RepositorioVeiculo;
import com.autobots.automanager.repositorios.RepositorioVenda;

@Service
@Transactional
public class VendaServico {

	@Autowired
	private RepositorioVenda repositorioVenda;

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	@Autowired
	private RepositorioVeiculo repositorioVeiculo;

	@Autowired
	private RepositorioMercadoria repositorioMercadoria;

	@Autowired
	private RepositorioServico repositorioServico;

	public List<Venda> listar() {
		return repositorioVenda.findAll();
	}

	public Optional<Venda> obter(Long id) {
		return repositorioVenda.findById(id);
	}

	public Venda cadastrar(Long idCliente, DtoCadastroVenda dto) {
		Venda venda = new Venda();
		venda.setIdentificacao(dto.getIdentificacao());
		venda.setCadastro(new Date());

		venda.setCliente(repositorioUsuario.findById(idCliente)
				.orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado: " + idCliente)));

		if (dto.getFuncionarioId() != null) {
			venda.setFuncionario(repositorioUsuario.findById(dto.getFuncionarioId())
					.orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado: " + dto.getFuncionarioId())));
		}
		if (dto.getVeiculoId() != null) {
			venda.setVeiculo(repositorioVeiculo.findById(dto.getVeiculoId())
					.orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado: " + dto.getVeiculoId())));
		}
		if (dto.getMercadoriaIds() != null) {
			for (Long mid : dto.getMercadoriaIds()) {
				Mercadoria m = repositorioMercadoria.findById(mid)
						.orElseThrow(() -> new IllegalArgumentException("Mercadoria não encontrada: " + mid));
				venda.getMercadorias().add(m);
			}
		}
		if (dto.getServicoIds() != null) {
			for (Long sid : dto.getServicoIds()) {
				Servico s = repositorioServico.findById(sid)
						.orElseThrow(() -> new IllegalArgumentException("Serviço não encontrado: " + sid));
				venda.getServicos().add(s);
			}
		}
		Venda salva = repositorioVenda.save(venda);
		// adiciona a venda na coleção do cliente e do funcionário
		salva.getCliente().getVendas().add(salva);
		repositorioUsuario.save(salva.getCliente());
		if (salva.getFuncionario() != null) {
			salva.getFuncionario().getVendas().add(salva);
			repositorioUsuario.save(salva.getFuncionario());
		}
		return salva;
	}

	public Optional<Venda> atualizar(DtoAtualizacaoVenda dto) {
		return repositorioVenda.findById(dto.getId()).map(venda -> {
			if (dto.getIdentificacao() != null) venda.setIdentificacao(dto.getIdentificacao());
			if (dto.getClienteId() != null) repositorioUsuario.findById(dto.getClienteId()).ifPresent(venda::setCliente);
			if (dto.getFuncionarioId() != null) repositorioUsuario.findById(dto.getFuncionarioId()).ifPresent(venda::setFuncionario);
			if (dto.getVeiculoId() != null) repositorioVeiculo.findById(dto.getVeiculoId()).ifPresent(venda::setVeiculo);
			return repositorioVenda.save(venda);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioVenda.existsById(id)) return false;
		// Remove da coleção de todos os usuários
		for (Usuario u : repositorioUsuario.findAll()) {
			if (u.getVendas().removeIf(v -> v.getId().equals(id))) {
				repositorioUsuario.save(u);
			}
		}
		// Remove da coleção de todas as empresas
		for (Empresa e : repositorioEmpresa.findAll()) {
			if (e.getVendas().removeIf(v -> v.getId().equals(id))) {
				repositorioEmpresa.save(e);
			}
		}
		repositorioVenda.deleteById(id);
		return true;
	}
}
