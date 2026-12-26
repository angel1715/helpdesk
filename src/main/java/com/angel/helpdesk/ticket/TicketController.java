package com.angel.helpdesk.ticket;

import com.angel.helpdesk.ticket.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController // Responde en JSON
@RequestMapping("/api/tickets") // Ruta base
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @PostMapping // Atiende POST
    @ResponseStatus(HttpStatus.CREATED) // Responde 201: creado
    public TicketResponse create(@Valid @RequestBody CreateTicketRequest request) {
        return service.create(request); // @Valid aplica las validaciones
    }

    @GetMapping // Atiende GET
    public PagedModel<TicketResponse> findAll(@PageableDefault(size = 10, sort = "createdAt",
            direction = Sort.Direction.DESC) Pageable pageable) {
        return new PagedModel<>(service.findAll(pageable)); // Datos + info de la página
    }

    @GetMapping("/{id}") // GET /api/tickets/1
    public TicketResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PatchMapping("/{id}/status") // PATCH: modifica solo una parte
    public TicketResponse changeStatus(@PathVariable Long id,
                                       @Valid @RequestBody UpdateStatusRequest request) {
        return service.changeStatus(id, request.status());
    }
}