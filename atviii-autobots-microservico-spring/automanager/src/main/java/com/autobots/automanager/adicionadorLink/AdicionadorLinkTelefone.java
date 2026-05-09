package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.TelefoneController;
import com.autobots.automanager.entitades.Telefone;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkTelefone implements RepresentationModelAssembler<Telefone, EntityModel<Telefone>> {

	@Override
	public EntityModel<Telefone> toModel(Telefone telefone) {
		return EntityModel.of(telefone,
				linkTo(methodOn(TelefoneController.class).obterTelefone(telefone.getId())).withSelfRel(),
				linkTo(methodOn(TelefoneController.class).obterTelefones()).withRel("telefones"));
	}
}
