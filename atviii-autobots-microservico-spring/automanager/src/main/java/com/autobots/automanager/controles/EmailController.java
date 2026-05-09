package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkEmail;
import com.autobots.automanager.dto.DtoAtualizacaoEmail;
import com.autobots.automanager.dto.DtoCadastroEmail;
import com.autobots.automanager.entitades.Email;
import com.autobots.automanager.servicos.EmailServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class EmailController {

	@Autowired
	private EmailServico emailServico;

	@Autowired
	private AdicionadorLinkEmail adicionadorLinkEmail;

	@GetMapping("/emails")
	public ResponseEntity<CollectionModel<EntityModel<Email>>> obterEmails() {
		List<EntityModel<Email>> modelos = emailServico.listar().stream()
				.map(adicionadorLinkEmail::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(EmailController.class).obterEmails()).withSelfRel()));
	}

	@GetMapping("/email/{id}")
	public ResponseEntity<EntityModel<Email>> obterEmail(@PathVariable Long id) {
		return emailServico.obter(id)
				.map(adicionadorLinkEmail::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{id}/email")
	public ResponseEntity<EntityModel<Email>> cadastrarEmail(
			@PathVariable Long id,
			@RequestBody DtoCadastroEmail dto) {
		return emailServico.cadastrar(id, dto)
				.map(adicionadorLinkEmail::toModel)
				.map(e -> ResponseEntity.status(HttpStatus.CREATED).body(e))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/email")
	public ResponseEntity<EntityModel<Email>> atualizarEmail(@RequestBody DtoAtualizacaoEmail dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return emailServico.atualizar(dto)
				.map(adicionadorLinkEmail::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/email/{id}")
	public ResponseEntity<Void> deletarEmail(@PathVariable Long id) {
		return emailServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
