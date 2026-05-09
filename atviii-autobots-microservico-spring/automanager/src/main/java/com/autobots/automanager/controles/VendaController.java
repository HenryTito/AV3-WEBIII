package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkVenda;
import com.autobots.automanager.dto.DtoAtualizacaoVenda;
import com.autobots.automanager.dto.DtoCadastroVenda;
import com.autobots.automanager.entitades.Venda;
import com.autobots.automanager.servicos.VendaServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class VendaController {

	@Autowired
	private VendaServico vendaServico;

	@Autowired
	private AdicionadorLinkVenda adicionadorLinkVenda;

	@GetMapping("/vendas")
	public ResponseEntity<CollectionModel<EntityModel<Venda>>> obterVendas() {
		List<EntityModel<Venda>> modelos = vendaServico.listar().stream()
				.map(adicionadorLinkVenda::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(VendaController.class).obterVendas()).withSelfRel()));
	}

	@GetMapping("/venda/{id}")
	public ResponseEntity<EntityModel<Venda>> obterVenda(@PathVariable Long id) {
		return vendaServico.obter(id)
				.map(adicionadorLinkVenda::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/usuario/{idCliente}/venda")
	public ResponseEntity<EntityModel<Venda>> cadastrarVenda(
			@PathVariable Long idCliente,
			@RequestBody DtoCadastroVenda dto) {
		try {
			Venda salvo = vendaServico.cadastrar(idCliente, dto);
			return ResponseEntity.status(HttpStatus.CREATED).body(adicionadorLinkVenda.toModel(salvo));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		}
	}

	@PutMapping("/venda")
	public ResponseEntity<EntityModel<Venda>> atualizarVenda(@RequestBody DtoAtualizacaoVenda dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return vendaServico.atualizar(dto)
				.map(adicionadorLinkVenda::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/venda/{id}")
	public ResponseEntity<Void> deletarVenda(@PathVariable Long id) {
		return vendaServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
