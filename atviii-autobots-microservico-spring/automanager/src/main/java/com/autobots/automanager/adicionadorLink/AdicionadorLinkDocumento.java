package com.autobots.automanager.adicionadorLink;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.DocumentoController;
import com.autobots.automanager.entitades.Documento;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AdicionadorLinkDocumento implements RepresentationModelAssembler<Documento, EntityModel<Documento>> {

	@Override
	public EntityModel<Documento> toModel(Documento documento) {
		return EntityModel.of(documento,
				linkTo(methodOn(DocumentoController.class).obterDocumento(documento.getId())).withSelfRel(),
				linkTo(methodOn(DocumentoController.class).obterDocumentos()).withRel("documentos"));
	}
}
