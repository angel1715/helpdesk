package com.angel.helpdesk.ticket;

import com.angel.helpdesk.common.NotFoundException;
import com.angel.helpdesk.ticket.dto.*;
import com.angel.helpdesk.user.User;
import com.angel.helpdesk.user.UserRepository;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.angel.helpdesk.common.ConflictException;


@Service                                   // Spring crea y administra este objeto
public class TicketService {

    private final TicketRepository repository;
    private final UserRepository users;

    public TicketService(TicketRepository repository, UserRepository users) {
        this.repository = repository;
        this.users = users;
    }

    @Transactional
    public TicketResponse create(CreateTicketRequest request, Authentication auth) {
        User owner = users.findByEmail(auth.getName()).orElseThrow();  // Usuario del token
        Ticket ticket = new Ticket(request.title(), request.description(), request.priority(), owner);
        return TicketResponse.from(repository.save(ticket));
    }

    @Transactional(readOnly = true)
    public Page<TicketResponse> findAll(Pageable pageable, Authentication auth) {
        Page<Ticket> page = isStaff(auth)
                ? repository.findAll(pageable)                           // Soporte: todos
                : repository.findByOwnerEmail(auth.getName(), pageable); // Usuario: los suyos
        return page.map(TicketResponse::from);
    }

    @Transactional(readOnly = true)
    public TicketResponse findById(Long id, Authentication auth) {
        Ticket ticket = getTicket(id);
        if (!isStaff(auth) && !ticket.getOwner().getEmail().equals(auth.getName())) {
            throw new NotFoundException("Ticket " + id + " no existe");  // No revela que existe
        }
        return TicketResponse.from(ticket);
    }

    private boolean isStaff(Authentication auth) {
        return auth.getAuthorities().stream().anyMatch(a ->
                a.getAuthority().equals("ROLE_AGENT") || a.getAuthority().equals("ROLE_ADMIN"));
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