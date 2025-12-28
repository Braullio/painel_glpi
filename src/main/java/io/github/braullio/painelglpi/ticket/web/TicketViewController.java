package io.github.braullio.painelglpi.ticket.web;

import io.github.braullio.painelglpi.enums.GlpiTicketPriority;
import io.github.braullio.painelglpi.enums.GlpiTicketStatus;
import io.github.braullio.painelglpi.ticket.TicketQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class TicketViewController {

    private final TicketQuery query;

    @GetMapping("/")
    public String home() {
        return "redirect:/tickets";
    }

    @GetMapping("/tickets")
    public String findAll(@RequestParam(required = false) GlpiTicketStatus status, @RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "10") int size, Model model) {

        TicketRequest request = TicketRequest.of(status, null);
        Pageable pageable = PageRequest.of(page, size, Sort.by("dataAbertura").descending());
        Page<TicketResponse> pageResult = query.findAll(request, pageable);
        model.addAttribute("tickets", pageResult.getContent());
        model.addAttribute("ticketsPage", pageResult);
        model.addAttribute("statusSelecionado", status);
        model.addAttribute("currentPage", page);
        return "tickets";
    }
}
