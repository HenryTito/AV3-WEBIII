package com.autobots.automanager.adicionadorLink;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.CredencialController;
import com.autobots.automanager.controles.DocumentoController;
import com.autobots.automanager.controles.EmailController;
import com.autobots.automanager.controles.EnderecoController;
import com.autobots.automanager.controles.MercadoriaController;
import com.autobots.automanager.controles.TelefoneController;
import com.autobots.automanager.controles.UsuarioController;
import com.autobots.automanager.controles.VeiculoController;
import com.autobots.automanager.controles.VendaController;
import com.autobots.automanager.entitades.Usuario;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkUsuario implements RepresentationModelAssembler<Usuario, EntityModel<Usuario>> {

	@Autowired
	private AdicionadorLinkVenda adicionadorLinkVenda;

	@Override
	public EntityModel<Usuario> toModel(Usuario usuario) {
		if (usuario.getTelefones() != null)
			usuario.getTelefones().forEach(t -> { t.removeLinks(); t.add(linkTo(methodOn(TelefoneController.class).obterTelefone(t.getId())).withSelfRel()); });
		if (usuario.getEndereco() != null) {
			usuario.getEndereco().removeLinks();
			usuario.getEndereco().add(linkTo(methodOn(EnderecoController.class).obterEndereco(usuario.getEndereco().getId())).withSelfRel());
		}
		if (usuario.getDocumentos() != null)
			usuario.getDocumentos().forEach(d -> { d.removeLinks(); d.add(linkTo(methodOn(DocumentoController.class).obterDocumento(d.getId())).withSelfRel()); });
		if (usuario.getEmails() != null)
			usuario.getEmails().forEach(e -> { e.removeLinks(); e.add(linkTo(methodOn(EmailController.class).obterEmail(e.getId())).withSelfRel()); });
		if (usuario.getCredenciais() != null)
			usuario.getCredenciais().forEach(c -> { c.removeLinks(); c.add(linkTo(methodOn(CredencialController.class).obterCredencial(c.getId())).withSelfRel()); });
		if (usuario.getMercadorias() != null)
			usuario.getMercadorias().forEach(m -> { m.removeLinks(); m.add(linkTo(methodOn(MercadoriaController.class).obterMercadoria(m.getId())).withSelfRel()); });
		if (usuario.getVeiculos() != null)
			usuario.getVeiculos().forEach(v -> { v.removeLinks(); v.add(linkTo(methodOn(VeiculoController.class).obterVeiculo(v.getId())).withSelfRel()); });
		if (usuario.getVendas() != null)
			usuario.getVendas().forEach(v -> { adicionadorLinkVenda.toModel(v); v.removeLinks(); v.add(linkTo(methodOn(VendaController.class).obterVenda(v.getId())).withSelfRel()); });
		return EntityModel.of(usuario,
				linkTo(methodOn(UsuarioController.class).obterUsuario(usuario.getId())).withSelfRel(),
				linkTo(methodOn(UsuarioController.class).obterUsuarios()).withRel("usuarios"));
	}
}
