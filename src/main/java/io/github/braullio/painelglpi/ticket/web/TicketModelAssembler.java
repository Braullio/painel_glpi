package io.github.braullio.painelglpi.ticket.web;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
class TicketModelAssembler implements RepresentationModelAssembler<TicketResponse, EntityModel<TicketResponse>> {

    @Override
    public EntityModel<TicketResponse> toModel(TicketResponse dto) {
        return EntityModel.of(dto, linkTo(methodOn(TicketRestV01.class).findOne(dto.ticketId())).withSelfRel());
    }
}

