ALTER TABLE tickets ADD COLUMN owner_id BIGINT REFERENCES users(id);  -- Llave foránea
UPDATE tickets SET owner_id = (SELECT MIN(id) FROM users);  -- Asigna dueño a los tickets viejos
ALTER TABLE tickets ALTER COLUMN owner_id SET NOT NULL;     -- Desde ahora es obligatorio
CREATE INDEX idx_tickets_owner ON tickets(owner_id);        -- Acelera "mis tickets"