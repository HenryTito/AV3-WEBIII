package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkVeiculo;
import com.autobots.automanager.dto.DtoAtualizacaoVeiculo;
import com.autobots.automanager.dto.DtoCadastroVeiculo;
import com.autobots.automanager.entitades.Veiculo;
import com.autobots.automanager.servicos.VeiculoServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class VeiculoController {

	@Autowired
	private VeiculoServico veiculoServico;

	@Autowired
	private AdicionadorLinkVeiculo adicionadorLinkVeiculo;

	@GetMapping("/veiculos")
	public ResponseEntity<CollectionModel<EntityModel<Veiculo>>> obterVeiculos() {
		List<EntityModel<Veiculo>> modelos = veiculoServico.listar().stream()
				.map(adicionadorLinkVeiculo::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(VeiculoController.class).obterVeiculos()).withSelfRel()));
	}

	@GetMapping("/veiculo/{id}")
	public ResponseEntity<EntityModel<Veiculo>> obterVeiculo(@PathVariable Long id) {
		return veiculoServico.obter(id)
				.map(adicionadorLinkVeiculo::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{id}/veiculo")
	public ResponseEntity<EntityModel<Veiculo>> cadastrarVeiculo(
			@PathVariable Long id,
			@RequestBody DtoCadastroVeiculo dto) {
		return veiculoServico.cadastrar(id, dto)
				.map(adicionadorLinkVeiculo::toModel)
				.map(v -> ResponseEntity.status(HttpStatus.CREATED).body(v))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/veiculo")
	public ResponseEntity<EntityModel<Veiculo>> atualizarVeiculo(@RequestBody DtoAtualizacaoVeiculo dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return veiculoServico.atualizar(dto)
				.map(adicionadorLinkVeiculo::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/veiculo/{id}")
	public ResponseEntity<Void> deletarVeiculo(@PathVariable Long id) {
		return veiculoServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
