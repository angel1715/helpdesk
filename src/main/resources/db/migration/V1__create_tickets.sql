CREATE TABLE tickets (                  -- Crea la tabla
                         id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,  -- ID automático y único
                         title       VARCHAR(150) NOT NULL,  -- Título obligatorio, máximo 150 caracteres
                         description TEXT NOT NULL,          -- Texto largo obligatorio
                         status      VARCHAR(20) NOT NULL,   -- Estado del ticket
                         priority    VARCHAR(20) NOT NULL,   -- Prioridad
                         created_at  TIMESTAMPTZ NOT NULL    -- Fecha de creación con zona horaria
);
CREATE INDEX idx_tickets_status ON tickets(status);  -- Acelera las búsquedas por estado