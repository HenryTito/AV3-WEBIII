package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.MercadoriaController;
import com.autobots.automanager.entitades.Mercadoria;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkMercadoria implements RepresentationModelAssembler<Mercadoria, EntityModel<Mercadoria>> {

	@Override
	public EntityModel<Mercadoria> toModel(Mercadoria mercadoria) {
		return EntityModel.of(mercadoria,
				linkTo(methodOn(MercadoriaController.class).obterMercadoria(mercadoria.getId())).withSelfRel(),
				linkTo(methodOn(MercadoriaController.class).obterMercadorias()).withRel("mercadorias"));
	}
}
