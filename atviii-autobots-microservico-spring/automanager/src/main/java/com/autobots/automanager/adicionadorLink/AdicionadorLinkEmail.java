package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.EmailController;
import com.autobots.automanager.entitades.Email;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkEmail implements RepresentationModelAssembler<Email, EntityModel<Email>> {

	@Override
	public EntityModel<Email> toModel(Email email) {
		return EntityModel.of(email,
				linkTo(methodOn(EmailController.class).obterEmail(email.getId())).withSelfRel(),
				linkTo(methodOn(EmailController.class).obterEmails()).withRel("emails"));
	}
}
