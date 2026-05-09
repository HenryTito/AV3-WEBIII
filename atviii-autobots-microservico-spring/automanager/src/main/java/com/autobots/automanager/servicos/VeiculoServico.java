package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoVeiculo;
import com.autobots.automanager.dto.DtoCadastroVeiculo;
import com.autobots.automanager.entitades.Veiculo;
import com.autobots.automanager.repositorios.RepositorioUsuario;
import com.autobots.automanager.repositorios.RepositorioVeiculo;

@Service
public class VeiculoServico {

	@Autowired
	private RepositorioVeiculo repositorioVeiculo;

	@Autowired
	private RepositorioUsuario repositorioUsuario;

	public List<Veiculo> listar() {
		return repositorioVeiculo.findAll();
	}

	public Optional<Veiculo> obter(Long id) {
		return repositorioVeiculo.findById(id);
	}

	public Optional<Veiculo> cadastrar(Long idProprietario, DtoCadastroVeiculo dto) {
		return repositorioUsuario.findById(idProprietario).map(proprietario -> {
			Veiculo veiculo = new Veiculo();
			veiculo.setTipo(dto.getTipo());
			veiculo.setModelo(dto.getModelo());
			veiculo.setPlaca(dto.getPlaca());
			veiculo.setProprietario(proprietario);
			Veiculo salvo = repositorioVeiculo.save(veiculo);
			proprietario.getVeiculos().add(salvo);
			repositorioUsuario.save(proprietario);
			return salvo;
		});
	}

	public Optional<Veiculo> atualizar(DtoAtualizacaoVeiculo dto) {
		return repositorioVeiculo.findById(dto.getId()).map(veiculo -> {
			if (dto.getTipo() != null) veiculo.setTipo(dto.getTipo());
			if (dto.getModelo() != null) veiculo.setModelo(dto.getModelo());
			if (dto.getPlaca() != null) veiculo.setPlaca(dto.getPlaca());
			return repositorioVeiculo.save(veiculo);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioVeiculo.existsById(id)) return false;
		repositorioUsuario.findAll().forEach(usuario -> {
			if (usuario.getVeiculos().removeIf(v -> v.getId().equals(id))) {
				repositorioUsuario.save(usuario);
			}
		});
		repositorioVeiculo.deleteById(id);
		return true;
	}
}
