package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkServico;
import com.autobots.automanager.dto.DtoAtualizacaoServico;
import com.autobots.automanager.dto.DtoCadastroServico;
import com.autobots.automanager.entitades.Servico;
import com.autobots.automanager.servicos.ServicoServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class ServicoController {

	@Autowired
	private ServicoServico servicoServico;

	@Autowired
	private AdicionadorLinkServico adicionadorLinkServico;

	@GetMapping("/servicos")
	public ResponseEntity<CollectionModel<EntityModel<Servico>>> obterServicos() {
		List<EntityModel<Servico>> modelos = servicoServico.listar().stream()
				.map(adicionadorLinkServico::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(ServicoController.class).obterServicos()).withSelfRel()));
	}

	@GetMapping("/servico/{id}")
	public ResponseEntity<EntityModel<Servico>> obterServico(@PathVariable Long id) {
		return servicoServico.obter(id)
				.map(adicionadorLinkServico::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/empresa/{id}/servico")
	public ResponseEntity<EntityModel<Servico>> cadastrarServico(
			@PathVariable Long id,
			@RequestBody DtoCadastroServico dto) {
		return servicoServico.cadastrarParaEmpresa(id, dto)
				.map(adicionadorLinkServico::toModel)
				.map(s -> ResponseEntity.status(HttpStatus.CREATED).body(s))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/servico")
	public ResponseEntity<EntityModel<Servico>> atualizarServico(@RequestBody DtoAtualizacaoServico dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return servicoServico.atualizar(dto)
				.map(adicionadorLinkServico::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/servico/{id}")
	public ResponseEntity<Void> deletarServico(@PathVariable Long id) {
		return servicoServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
