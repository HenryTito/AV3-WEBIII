package com.autobots.automanager.servicos;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autobots.automanager.dto.DtoAtualizacaoEndereco;
import com.autobots.automanager.dto.DtoCadastroEndereco;
import com.autobots.automanager.entitades.Endereco;
import com.autobots.automanager.repositorios.RepositorioEmpresa;
import com.autobots.automanager.repositorios.RepositorioEndereco;
import com.autobots.automanager.repositorios.RepositorioUsuario;

@Service
public class EnderecoServico {

@Autowired
private RepositorioEndereco repositorioEndereco;

@Autowired
private RepositorioUsuario repositorioUsuario;

@Autowired
private RepositorioEmpresa repositorioEmpresa;

public List<Endereco> listar() {
return repositorioEndereco.findAll();
}

public Optional<Endereco> obter(Long id) {
return repositorioEndereco.findById(id);
}

public Optional<Endereco> definirParaUsuario(Long idUsuario, DtoCadastroEndereco dto) {
return repositorioUsuario.findById(idUsuario).map(usuario -> {
Endereco salvo = repositorioEndereco.save(construir(dto));
usuario.setEndereco(salvo);
repositorioUsuario.save(usuario);
return salvo;
});
}

public Optional<Endereco> definirParaEmpresa(Long idEmpresa, DtoCadastroEndereco dto) {
return repositorioEmpresa.findById(idEmpresa).map(empresa -> {
Endereco salvo = repositorioEndereco.save(construir(dto));
empresa.setEndereco(salvo);
repositorioEmpresa.save(empresa);
return salvo;
});
}

private Endereco construir(DtoCadastroEndereco dto) {
Endereco endereco = new Endereco();
endereco.setEstado(dto.getEstado());
endereco.setCidade(dto.getCidade());
endereco.setBairro(dto.getBairro());
endereco.setRua(dto.getRua());
endereco.setNumero(dto.getNumero());
endereco.setCodigoPostal(dto.getCodigoPostal());
endereco.setInformacoesAdicionais(dto.getInformacoesAdicionais());
return endereco;
}

public Optional<Endereco> atualizar(DtoAtualizacaoEndereco dto) {
return repositorioEndereco.findById(dto.getId()).map(endereco -> {
if (dto.getEstado() != null) endereco.setEstado(dto.getEstado());
if (dto.getCidade() != null) endereco.setCidade(dto.getCidade());
if (dto.getBairro() != null) endereco.setBairro(dto.getBairro());
if (dto.getRua() != null) endereco.setRua(dto.getRua());
if (dto.getNumero() != null) endereco.setNumero(dto.getNumero());
if (dto.getCodigoPostal() != null) endereco.setCodigoPostal(dto.getCodigoPostal());
if (dto.getInformacoesAdicionais() != null) endereco.setInformacoesAdicionais(dto.getInformacoesAdicionais());
return repositorioEndereco.save(endereco);
});
}

public boolean deletar(Long id) {
if (!repositorioEndereco.existsById(id)) return false;
repositorioUsuario.findAll().forEach(usuario -> {
if (usuario.getEndereco() != null && usuario.getEndereco().getId().equals(id)) {
usuario.setEndereco(null);
repositorioUsuario.save(usuario);
}
});
repositorioEmpresa.findAll().forEach(empresa -> {
if (empresa.getEndereco() != null && empresa.getEndereco().getId().equals(id)) {
empresa.setEndereco(null);
repositorioEmpresa.save(empresa);
}
});
return true;
}
}