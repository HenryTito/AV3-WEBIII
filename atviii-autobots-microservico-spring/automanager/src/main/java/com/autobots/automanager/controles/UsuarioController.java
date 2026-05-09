package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.adicionadorLink.AdicionadorLinkUsuario;
import com.autobots.automanager.dto.DtoAtualizacaoUsuario;
import com.autobots.automanager.dto.DtoCadastroUsuario;
import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.servicos.UsuarioServico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class UsuarioController {

	@Autowired
	private UsuarioServico usuarioServico;

	@Autowired
	private AdicionadorLinkUsuario adicionadorLinkUsuario;

	@GetMapping("/usuarios")
	public ResponseEntity<CollectionModel<EntityModel<Usuario>>> obterUsuarios() {
		List<EntityModel<Usuario>> modelos = usuarioServico.listar().stream()
				.map(adicionadorLinkUsuario::toModel)
				.collect(Collectors.toList());
		return ResponseEntity.ok(CollectionModel.of(modelos,
				linkTo(methodOn(UsuarioController.class).obterUsuarios()).withSelfRel()));
	}

	@GetMapping("/usuario/{id}")
	public ResponseEntity<EntityModel<Usuario>> obterUsuario(@PathVariable Long id) {
		return usuarioServico.obter(id)
				.map(adicionadorLinkUsuario::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/empresa/{idEmpresa}/usuario")
	public ResponseEntity<EntityModel<Usuario>> cadastrarUsuario(
			@PathVariable Long idEmpresa,
			@RequestBody DtoCadastroUsuario dto) {
		return usuarioServico.cadastrar(idEmpresa, dto)
				.map(adicionadorLinkUsuario::toModel)
				.map(u -> ResponseEntity.status(HttpStatus.CREATED).body(u))
				.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/usuario")
	public ResponseEntity<EntityModel<Usuario>> atualizarUsuario(@RequestBody DtoAtualizacaoUsuario dto) {
		if (dto.getId() == null) return ResponseEntity.badRequest().build();
		return usuarioServico.atualizar(dto)
				.map(adicionadorLinkUsuario::toModel)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/usuario/{id}")
	public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
		return usuarioServico.deletar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
