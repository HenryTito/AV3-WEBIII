package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkMercadoria;
import com.autobots.automanager.dto.DtoAtualizacaoMercadoria;
import com.autobots.automanager.dto.DtoCadastroMercadoria;
import com.autobots.automanager.entitades.Mercadoria;
import com.autobots.automanager.servicos.MercadoriaServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class MercadoriaController {

	@Autowired
	private MercadoriaServico mercadoriaServico;

	@Autowired
	private AdicionadorLinkMercadoria adicionadorLinkMercadoria;

	@GetMapping("/mercadorias")
	public ResponseEntity<CollectionModel<EntityModel<Mercadoria>>> obterMercadorias() {
		List<EntityModel<Mercadoria>> modelos = mercadoriaServico.listar().stream()
				.map(adicionadorLinkMercadoria::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(MercadoriaController.class).obterMercadorias()).withSelfRel()));
	}

	@GetMapping("/mercadoria/{id}")
	public ResponseEntity<EntityModel<Mercadoria>> obterMercadoria(@PathVariable Long id) {
		return mercadoriaServico.obter(id)
				.map(adicionadorLinkMercadoria::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/empresa/{id}/mercadoria")
	public ResponseEntity<EntityModel<Mercadoria>> cadastrarMercadoria(
			@PathVariable Long id,
			@RequestBody DtoCadastroMercadoria dto) {
		return mercadoriaServico.cadastrarParaEmpresa(id, dto)
				.map(adicionadorLinkMercadoria::toModel)
				.map(m -> ResponseEntity.status(HttpStatus.CREATED).body(m))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/mercadoria")
	public ResponseEntity<EntityModel<Mercadoria>> atualizarMercadoria(@RequestBody DtoAtualizacaoMercadoria dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return mercadoriaServico.atualizar(dto)
				.map(adicionadorLinkMercadoria::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/mercadoria/{id}")
	public ResponseEntity<Void> deletarMercadoria(@PathVariable Long id) {
		return mercadoriaServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
