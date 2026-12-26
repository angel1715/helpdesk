export interface Ticket {
  id: number;
  title: string;
  status: string;
  priority: string;
  createdAt: string;
}

export interface TicketPage {
  content: Ticket[];                                // Tickets de esta página
  page: { number: number; totalPages: number };     // Info de paginación
}
