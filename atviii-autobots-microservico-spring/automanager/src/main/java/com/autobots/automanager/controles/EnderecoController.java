package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkEndereco;
import com.autobots.automanager.dto.DtoAtualizacaoEndereco;
import com.autobots.automanager.dto.DtoCadastroEndereco;
import com.autobots.automanager.entitades.Endereco;
import com.autobots.automanager.servicos.EnderecoServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class EnderecoController {

	@Autowired
	private EnderecoServico enderecoServico;

	@Autowired
	private AdicionadorLinkEndereco adicionadorLinkEndereco;

	@GetMapping("/enderecos")
	public ResponseEntity<CollectionModel<EntityModel<Endereco>>> obterEnderecos() {
		List<EntityModel<Endereco>> modelos = enderecoServico.listar().stream()
				.map(adicionadorLinkEndereco::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(EnderecoController.class).obterEnderecos()).withSelfRel()));
	}

	@GetMapping("/endereco/{id}")
	public ResponseEntity<EntityModel<Endereco>> obterEndereco(@PathVariable Long id) {
		return enderecoServico.obter(id)
				.map(adicionadorLinkEndereco::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{id}/endereco")
	public ResponseEntity<EntityModel<Endereco>> cadastrarEnderecoParaUsuario(
			@PathVariable Long id,
			@RequestBody DtoCadastroEndereco dto) {
		return enderecoServico.definirParaUsuario(id, dto)
				.map(adicionadorLinkEndereco::toModel)
				.map(e -> ResponseEntity.status(HttpStatus.CREATED).body(e))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/empresa/{id}/endereco")
	public ResponseEntity<EntityModel<Endereco>> cadastrarEnderecoParaEmpresa(
			@PathVariable Long id,
			@RequestBody DtoCadastroEndereco dto) {
		return enderecoServico.definirParaEmpresa(id, dto)
				.map(adicionadorLinkEndereco::toModel)
				.map(e -> ResponseEntity.status(HttpStatus.CREATED).body(e))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/endereco")
	public ResponseEntity<EntityModel<Endereco>> atualizarEndereco(@RequestBody DtoAtualizacaoEndereco dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return enderecoServico.atualizar(dto)
				.map(adicionadorLinkEndereco::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/endereco/{id}")
	public ResponseEntity<Void> deletarEndereco(@PathVariable Long id) {
		return enderecoServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
