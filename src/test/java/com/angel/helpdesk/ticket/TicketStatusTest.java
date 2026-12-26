package com.angel.helpdesk.ticket;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.assertj.core.api.Assertions.assertThat;

class TicketStatusTest {

    @ParameterizedTest              // La misma prueba con varios datos
    @CsvSource({                    // actual, siguiente, resultado esperado
            "OPEN, IN_PROGRESS, true",
            "OPEN, RESOLVED, false",
            "IN_PROGRESS, RESOLVED, true",
            "RESOLVED, IN_PROGRESS, true",
            "CLOSED, OPEN, false"
    })
    void validaCambiosDeEstado(TicketStatus actual, TicketStatus siguiente, boolean esperado) {
        assertThat(actual.canChangeTo(siguiente)).isEqualTo(esperado);  // Compara
    }
}