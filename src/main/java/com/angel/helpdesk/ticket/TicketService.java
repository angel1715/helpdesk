package com.angel.helpdesk.ticket;

import com.angel.helpdesk.common.NotFoundException;
import com.angel.helpdesk.ticket.dto.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.angel.helpdesk.common.ConflictException;

@Service                                   // Spring crea y administra este objeto
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {   // Inyección de dependencias
        this.repository = repository;
    }

    @Transactional // Todo se guarda, o nada
    public TicketResponse create(CreateTicketRequest request) {
        Ticket ticket = new Ticket(request.title(), request.description(), request.priority());
        return TicketResponse.from(repository.save(ticket));   // Hace el INSERT
    }

    @Transactional(readOnly = true) // Solo lectura
    public Page<TicketResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(TicketResponse::from);  // SELECT por páginas
        /*TicketResponse::from, = referencia a método que le pasa automáticamente cada entidad Ticket al método from
          es lo mismo que .map(ticket -> TicketResponse.from(ticket)),
          Sin embargo, cuando la función lambda lo único que hace es tomar un parámetro y
           pasárselo directamente a un método estático, Java te permite abreviarlo con ::
        */
    }

    @Transactional(readOnly = true)
    public TicketResponse findById(Long id) {
        return TicketResponse.from(getTicket(id));
    }

    @Transactional
    public TicketResponse changeStatus(Long id, TicketStatus next) {
        Ticket ticket = getTicket(id);
        ticket.changeStatus(next); // Sin save(): JPA detecta el cambio (dirty checking)
        return TicketResponse.from(ticket);
    }

    private Ticket getTicket(Long id) { // Busca o lanza el error 404
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket " + id + " no existe"));
    }
}