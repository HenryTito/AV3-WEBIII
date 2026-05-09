package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkTelefone;
import com.autobots.automanager.dto.DtoAtualizacaoTelefone;
import com.autobots.automanager.dto.DtoCadastroTelefone;
import com.autobots.automanager.entitades.Telefone;
import com.autobots.automanager.servicos.TelefoneServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class TelefoneController {

	@Autowired
	private TelefoneServico telefoneServico;

	@Autowired
	private AdicionadorLinkTelefone adicionadorLinkTelefone;

	@GetMapping("/telefones")
	public ResponseEntity<CollectionModel<EntityModel<Telefone>>> obterTelefones() {
		List<EntityModel<Telefone>> modelos = telefoneServico.listar().stream()
				.map(adicionadorLinkTelefone::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(TelefoneController.class).obterTelefones()).withSelfRel()));
	}

	@GetMapping("/telefone/{id}")
	public ResponseEntity<EntityModel<Telefone>> obterTelefone(@PathVariable Long id) {
		return telefoneServico.obter(id)
				.map(adicionadorLinkTelefone::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{id}/telefone")
	public ResponseEntity<EntityModel<Telefone>> cadastrarTelefoneParaUsuario(
			@PathVariable Long id,
			@RequestBody DtoCadastroTelefone dto) {
		return telefoneServico.cadastrarParaUsuario(id, dto)
				.map(adicionadorLinkTelefone::toModel)
				.map(t -> ResponseEntity.status(HttpStatus.CREATED).body(t))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/empresa/{id}/telefone")
	public ResponseEntity<EntityModel<Telefone>> cadastrarTelefoneParaEmpresa(
			@PathVariable Long id,
			@RequestBody DtoCadastroTelefone dto) {
		return telefoneServico.cadastrarParaEmpresa(id, dto)
				.map(adicionadorLinkTelefone::toModel)
				.map(t -> ResponseEntity.status(HttpStatus.CREATED).body(t))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/telefone")
	public ResponseEntity<EntityModel<Telefone>> atualizarTelefone(@RequestBody DtoAtualizacaoTelefone dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return telefoneServico.atualizar(dto)
				.map(adicionadorLinkTelefone::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/telefone/{id}")
	public ResponseEntity<Void> deletarTelefone(@PathVariable Long id) {
		return telefoneServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
