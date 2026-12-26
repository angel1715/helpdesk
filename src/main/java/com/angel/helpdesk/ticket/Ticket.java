package com.angel.helpdesk.ticket;

import com.angel.helpdesk.common.ConflictException;
import com.angel.helpdesk.user.User;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id                                  // Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // La base genera el ID
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING) // Guarda el texto "OPEN", no el número 0
    @Column(nullable = false, length = 20)
    private TicketStatus status = TicketStatus.OPEN; // Todo ticket nace abierto

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Priority priority;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)  // Muchos tickets, un dueño
    @JoinColumn(name = "owner_id")                        // Columna que los relaciona
    private User owner;

    @CreationTimestamp                   // Hibernate pone la fecha al guardar
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Ticket() {}                // Constructor vacío que JPA exige

    public Ticket(String title, String description, Priority priority, User owner) {  //El que usarás tú
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.owner = owner;
    }

    // Getters: permiten leer los datos sin modificarlos directamente
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TicketStatus getStatus() { return status; }
    public Priority getPriority() { return priority; }
    public User getOwner() { return owner; }
    public Instant getCreatedAt() { return createdAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                      // Es el mismo objeto
        if (!(o instanceof Ticket other)) return false;  // No es un Ticket
        return id != null && id.equals(other.getId());   // Mismo ID = mismo ticket
    }

    @Override
    public int hashCode() {
        return Ticket.class.hashCode();  // Fijo: no cambia cuando se asigna el ID
    }

    public void changeStatus(TicketStatus next) { // La entidad protege su regla
        if (!status.canChangeTo(next)) {
            throw new ConflictException("No se puede pasar de " + status + " a " + next);
        }

        this.status = next; //this hace referencia al objeto al cual esta llamando a este metodo
    }
}
