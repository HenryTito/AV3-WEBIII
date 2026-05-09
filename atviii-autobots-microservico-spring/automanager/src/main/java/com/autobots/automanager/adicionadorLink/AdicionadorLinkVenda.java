package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.MercadoriaController;
import com.autobots.automanager.controles.ServicoController;
import com.autobots.automanager.controles.VendaController;
import com.autobots.automanager.entitades.Venda;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkVenda implements RepresentationModelAssembler<Venda, EntityModel<Venda>> {

	@Override
	public EntityModel<Venda> toModel(Venda venda) {
		if (venda.getMercadorias() != null)
			venda.getMercadorias().forEach(m -> { m.removeLinks(); m.add(linkTo(methodOn(MercadoriaController.class).obterMercadoria(m.getId())).withSelfRel()); });
		if (venda.getServicos() != null)
			venda.getServicos().forEach(s -> { s.removeLinks(); s.add(linkTo(methodOn(ServicoController.class).obterServico(s.getId())).withSelfRel()); });
		return EntityModel.of(venda,
				linkTo(methodOn(VendaController.class).obterVenda(venda.getId())).withSelfRel(),
				linkTo(methodOn(VendaController.class).obterVendas()).withRel("vendas"));
	}
}
