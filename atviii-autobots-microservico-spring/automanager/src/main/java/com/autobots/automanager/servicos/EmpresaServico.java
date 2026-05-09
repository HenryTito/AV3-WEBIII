package com.autobots.automanager.servicos;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoEmpresa;
import com.autobots.automanager.dto.DtoCadastroEmpresa;
import com.autobots.automanager.entitades.Empresa;
import com.autobots.automanager.repositorios.RepositorioEmpresa;

@Service
public class EmpresaServico {

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	public List<Empresa> listar() {
		return repositorioEmpresa.findAll();
	}

	public Optional<Empresa> obter(Long id) {
		return repositorioEmpresa.findById(id);
	}

	public Empresa cadastrar(DtoCadastroEmpresa dto) {
		Empresa empresa = new Empresa();
		empresa.setRazaoSocial(dto.getRazaoSocial());
		empresa.setNomeFantasia(dto.getNomeFantasia());
		empresa.setEndereco(dto.getEndereco());
		empresa.setCadastro(new Date());
		if (dto.getTelefones() != null) {
			empresa.getTelefones().addAll(dto.getTelefones());
		}
		return repositorioEmpresa.save(empresa);
	}

	public Optional<Empresa> atualizar(DtoAtualizacaoEmpresa dto) {
		return repositorioEmpresa.findById(dto.getId()).map(empresa -> {
			if (dto.getRazaoSocial() != null) empresa.setRazaoSocial(dto.getRazaoSocial());
			if (dto.getNomeFantasia() != null) empresa.setNomeFantasia(dto.getNomeFantasia());
			if (dto.getEndereco() != null) empresa.setEndereco(dto.getEndereco());
			return repositorioEmpresa.save(empresa);
		});
	}

	public boolean deletar(Long id) {
		if (!repositorioEmpresa.existsById(id)) return false;
		repositorioEmpresa.deleteById(id);
		return true;
	}
}
