package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkCredencial;
import com.autobots.automanager.dto.DtoAtualizacaoCredencial;
import com.autobots.automanager.dto.DtoCadastroCredencial;
import com.autobots.automanager.entitades.Credencial;
import com.autobots.automanager.servicos.CredencialServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class CredencialController {

	@Autowired
	private CredencialServico credencialServico;

	@Autowired
	private AdicionadorLinkCredencial adicionadorLinkCredencial;

	@GetMapping("/credenciais")
	public ResponseEntity<CollectionModel<EntityModel<Credencial>>> obterCredenciais() {
		List<EntityModel<Credencial>> modelos = credencialServico.listar().stream()
				.map(adicionadorLinkCredencial::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(CredencialController.class).obterCredenciais()).withSelfRel()));
	}

	@GetMapping("/credencial/{id}")
	public ResponseEntity<EntityModel<Credencial>> obterCredencial(@PathVariable Long id) {
		return credencialServico.obter(id)
				.map(adicionadorLinkCredencial::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{id}/credencial")
	public ResponseEntity<EntityModel<Credencial>> cadastrarCredencial(
			@PathVariable Long id,
			@RequestBody DtoCadastroCredencial dto) {
		return credencialServico.cadastrar(id, dto)
				.map(adicionadorLinkCredencial::toModel)
				.map(c -> ResponseEntity.status(HttpStatus.CREATED).body(c))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/credencial")
	public ResponseEntity<EntityModel<Credencial>> atualizarCredencial(@RequestBody DtoAtualizacaoCredencial dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return credencialServico.atualizar(dto)
				.map(adicionadorLinkCredencial::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/credencial/{id}")
	public ResponseEntity<Void> deletarCredencial(@PathVariable Long id) {
		return credencialServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
