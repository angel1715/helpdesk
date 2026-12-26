package com.angel.helpdesk.ticket;

import com.angel.helpdesk.ticket.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController // Responde en JSON
@RequestMapping("/api/tickets") // Ruta base
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse create(@Valid @RequestBody CreateTicketRequest request, Authentication auth) {
        return service.create(request, auth);
    }

    @GetMapping
    public PagedModel<TicketResponse> findAll(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
            Authentication auth) {
        return new PagedModel<>(service.findAll(pageable, auth));
    }

    @GetMapping("/{id}")
    public TicketResponse findById(@PathVariable Long id, Authentication auth) {
        return service.findById(id, auth);
    }

    @PatchMapping("/{id}/status") // PATCH: modifica solo una parte
    public TicketResponse changeStatus(@PathVariable Long id,
                                       @Valid @RequestBody UpdateStatusRequest request) {
        return service.changeStatus(id, request.status());
    }
}