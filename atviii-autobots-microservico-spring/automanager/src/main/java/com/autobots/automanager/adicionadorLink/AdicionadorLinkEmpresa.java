package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.EnderecoController;
import com.autobots.automanager.controles.EmpresaController;
import com.autobots.automanager.controles.MercadoriaController;
import com.autobots.automanager.controles.ServicoController;
import com.autobots.automanager.controles.TelefoneController;
import com.autobots.automanager.controles.UsuarioController;
import com.autobots.automanager.controles.VendaController;
import com.autobots.automanager.entitades.Empresa;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkEmpresa implements RepresentationModelAssembler<Empresa, EntityModel<Empresa>> {

	@Override
	public EntityModel<Empresa> toModel(Empresa empresa) {
		if (empresa.getTelefones() != null)
			empresa.getTelefones().forEach(t -> { t.removeLinks(); t.add(linkTo(methodOn(TelefoneController.class).obterTelefone(t.getId())).withSelfRel()); });
		if (empresa.getEndereco() != null) {
			empresa.getEndereco().removeLinks();
			empresa.getEndereco().add(linkTo(methodOn(EnderecoController.class).obterEndereco(empresa.getEndereco().getId())).withSelfRel());
		}
		if (empresa.getUsuarios() != null)
			empresa.getUsuarios().forEach(u -> { u.removeLinks(); u.add(linkTo(methodOn(UsuarioController.class).obterUsuario(u.getId())).withSelfRel()); });
		if (empresa.getMercadorias() != null)
			empresa.getMercadorias().forEach(m -> { m.removeLinks(); m.add(linkTo(methodOn(MercadoriaController.class).obterMercadoria(m.getId())).withSelfRel()); });
		if (empresa.getServicos() != null)
			empresa.getServicos().forEach(s -> { s.removeLinks(); s.add(linkTo(methodOn(ServicoController.class).obterServico(s.getId())).withSelfRel()); });
		if (empresa.getVendas() != null)
			empresa.getVendas().forEach(v -> { v.removeLinks(); v.add(linkTo(methodOn(VendaController.class).obterVenda(v.getId())).withSelfRel()); });
		return EntityModel.of(empresa,
				linkTo(methodOn(EmpresaController.class).obterEmpresa(empresa.getId())).withSelfRel(),
				linkTo(methodOn(EmpresaController.class).obterEmpresas()).withRel("empresas"));
	}
}
