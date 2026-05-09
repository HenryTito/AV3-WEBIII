package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.VeiculoController;
import com.autobots.automanager.entitades.Veiculo;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkVeiculo implements RepresentationModelAssembler<Veiculo, EntityModel<Veiculo>> {

	@Override
	public EntityModel<Veiculo> toModel(Veiculo veiculo) {
		return EntityModel.of(veiculo,
				linkTo(methodOn(VeiculoController.class).obterVeiculo(veiculo.getId())).withSelfRel(),
				linkTo(methodOn(VeiculoController.class).obterVeiculos()).withRel("veiculos"));
	}
}
