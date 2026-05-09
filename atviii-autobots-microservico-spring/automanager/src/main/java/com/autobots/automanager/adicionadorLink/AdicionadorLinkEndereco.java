package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.EnderecoController;
import com.autobots.automanager.entitades.Endereco;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkEndereco implements RepresentationModelAssembler<Endereco, EntityModel<Endereco>> {

	@Override
	public EntityModel<Endereco> toModel(Endereco endereco) {
		return EntityModel.of(endereco,
				linkTo(methodOn(EnderecoController.class).obterEndereco(endereco.getId())).withSelfRel(),
				linkTo(methodOn(EnderecoController.class).obterEnderecos()).withRel("enderecos"));
	}
}
