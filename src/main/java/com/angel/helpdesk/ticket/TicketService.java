package com.angel.helpdesk.ticket;

import com.angel.helpdesk.ticket.dto.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service                                   // Spring crea y administra este objeto
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {   // Inyección de dependencias
        this.repository = repository;
    }

    @Transactional                         // Todo se guarda, o nada
    public TicketResponse create(CreateTicketRequest request) {
        Ticket ticket = new Ticket(request.title(), request.description(), request.priority());
        return TicketResponse.from(repository.save(ticket));   // Hace el INSERT
    }

    @Transactional(readOnly = true)        // Solo lectura
    public Page<TicketResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(TicketResponse::from);  // SELECT por páginas
    }
}