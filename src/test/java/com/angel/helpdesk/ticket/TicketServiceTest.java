package com.angel.helpdesk.ticket;

import com.angel.helpdesk.common.NotFoundException;
import com.angel.helpdesk.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)      // Activa Mockito
class TicketServiceTest {

    @Mock
    UserRepository users;
    @Mock TicketRepository repository;   // Repositorio falso, sin base de datos
    @InjectMocks TicketService service;  // Servicio real que usa el falso


    @Test
    void lanzaErrorSiElTicketNoExiste() {
        when(repository.findById(99L)).thenReturn(Optional.empty());  // Preparar

        assertThatThrownBy(() -> service.findById(99L, null))              // Ejecutar
                .isInstanceOf(NotFoundException.class)                // Verificar
                .hasMessageContaining("99");
    }
}