package com.angel.helpdesk.ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;

public interface TicketRepository extends JpaRepository<Ticket, Long>{
    Page<Ticket> findByOwnerEmail(String email, Pageable pageable);  // Filtra por correo del dueño
}
