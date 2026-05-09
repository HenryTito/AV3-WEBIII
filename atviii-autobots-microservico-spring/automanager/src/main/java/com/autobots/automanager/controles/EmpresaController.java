package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkEmpresa;
import com.autobots.automanager.dto.DtoAtualizacaoEmpresa;
import com.autobots.automanager.dto.DtoCadastroEmpresa;
import com.autobots.automanager.entitades.Empresa;
import com.autobots.automanager.servicos.EmpresaServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class EmpresaController {

	@Autowired
	private EmpresaServico empresaServico;

	@Autowired
	private AdicionadorLinkEmpresa adicionadorLinkEmpresa;

	@GetMapping("/empresas")
	public ResponseEntity<CollectionModel<EntityModel<Empresa>>> obterEmpresas() {
		List<EntityModel<Empresa>> modelos = empresaServico.listar().stream()
				.map(adicionadorLinkEmpresa::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(EmpresaController.class).obterEmpresas()).withSelfRel()));
	}

	@GetMapping("/empresa/{id}")
	public ResponseEntity<EntityModel<Empresa>> obterEmpresa(@PathVariable Long id) {
		return empresaServico.obter(id)
				.map(adicionadorLinkEmpresa::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/empresa")
	public ResponseEntity<EntityModel<Empresa>> cadastrarEmpresa(@RequestBody DtoCadastroEmpresa dto) {
		Empresa salvo = empresaServico.cadastrar(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(adicionadorLinkEmpresa.toModel(salvo));
	}

	@PutMapping("/empresa")
	public ResponseEntity<EntityModel<Empresa>> atualizarEmpresa(@RequestBody DtoAtualizacaoEmpresa dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return empresaServico.atualizar(dto)
				.map(adicionadorLinkEmpresa::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/empresa/{id}")
	public ResponseEntity<Void> deletarEmpresa(@PathVariable Long id) {
		return empresaServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
