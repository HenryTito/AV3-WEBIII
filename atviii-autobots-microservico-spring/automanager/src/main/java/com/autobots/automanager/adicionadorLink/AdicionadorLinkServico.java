package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.ServicoController;
import com.autobots.automanager.entitades.Servico;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkServico implements RepresentationModelAssembler<Servico, EntityModel<Servico>> {

	@Override
	public EntityModel<Servico> toModel(Servico servico) {
		return EntityModel.of(servico,
				linkTo(methodOn(ServicoController.class).obterServico(servico.getId())).withSelfRel(),
				linkTo(methodOn(ServicoController.class).obterServicos()).withRel("servicos"));
	}
}
