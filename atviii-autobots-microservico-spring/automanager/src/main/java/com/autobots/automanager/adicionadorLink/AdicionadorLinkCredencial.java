package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.CredencialController;
import com.autobots.automanager.entitades.Credencial;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkCredencial implements RepresentationModelAssembler<Credencial, EntityModel<Credencial>> {

	@Override
	public EntityModel<Credencial> toModel(Credencial credencial) {
		return EntityModel.of(credencial,
				linkTo(methodOn(CredencialController.class).obterCredencial(credencial.getId())).withSelfRel(),
				linkTo(methodOn(CredencialController.class).obterCredenciais()).withRel("credenciais"));
	}
}
