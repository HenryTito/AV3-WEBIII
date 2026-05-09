package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkDocumento;
import com.autobots.automanager.dto.DtoAtualizacaoDocumento;
import com.autobots.automanager.dto.DtoCadastroDocumento;
import com.autobots.automanager.entitades.Documento;
import com.autobots.automanager.servicos.DocumentoServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class DocumentoController {

	@Autowired
	private DocumentoServico documentoServico;

	@Autowired
	private AdicionadorLinkDocumento adicionadorLinkDocumento;

	@GetMapping("/documentos")
	public ResponseEntity<CollectionModel<EntityModel<Documento>>> obterDocumentos() {
		List<EntityModel<Documento>> modelos = documentoServico.listar().stream()
				.map(adicionadorLinkDocumento::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(DocumentoController.class).obterDocumentos()).withSelfRel()));
	}

	@GetMapping("/documento/{id}")
	public ResponseEntity<EntityModel<Documento>> obterDocumento(@PathVariable Long id) {
		return documentoServico.obter(id)
				.map(adicionadorLinkDocumento::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{id}/documento")
	public ResponseEntity<EntityModel<Documento>> cadastrarDocumento(
			@PathVariable Long id,
			@RequestBody DtoCadastroDocumento dto) {
		return documentoServico.cadastrar(id, dto)
				.map(adicionadorLinkDocumento::toModel)
				.map(d -> ResponseEntity.status(HttpStatus.CREATED).body(d))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/documento")
	public ResponseEntity<EntityModel<Documento>> atualizarDocumento(@RequestBody DtoAtualizacaoDocumento dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return documentoServico.atualizar(dto)
				.map(adicionadorLinkDocumento::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/documento/{id}")
	public ResponseEntity<Void> deletarDocumento(@PathVariable Long id) {
		return documentoServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
