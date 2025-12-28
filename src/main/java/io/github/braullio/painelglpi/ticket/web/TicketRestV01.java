package io.github.braullio.painelglpi.ticket.web;

import io.github.braullio.painelglpi.ticket.TicketQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
class TicketRestV01 {

    private final TicketQuery query;
    private final TicketModelAssembler assembler;

    @GetMapping("/tickets")
    PagedModel<EntityModel<TicketResponse>> findAll(TicketRequest request, Pageable pageable,
                                                    PagedResourcesAssembler<TicketResponse> pagedAssembler) {
        return pagedAssembler.toModel(query.findAll(request, pageable), assembler);
    }

    @GetMapping("/tickets/{ticketId}")
    EntityModel<TicketResponse> findOne(@PathVariable String ticketId) {
        return assembler.toModel(query.getByTicketId(ticketId));
    }
}
