import { DatePipe } from '@angular/common';
import { httpResource } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { TicketPage } from './ticket';
import { TicketForm } from './ticket-form';

@Component({
  selector: 'app-ticket-list',
  imports: [DatePipe, TicketForm],                       // Para dar formato a fechas
  template: `
    <h1>Tickets</h1>
    <button (click)="logout()">Salir</button>
    <app-ticket-form (created)="refresh()" />

    @if (tickets.isLoading()) {
      <p>Cargando...</p>
    } @else if (tickets.error()) {
      <p>No se pudieron cargar. Vuelve a iniciar sesión.</p>
    } @else if (tickets.hasValue()) {
      <ul>
        @for (t of tickets.value().content; track t.id) {
          <li>{{ t.title }} - {{ t.status }} - {{ t.priority }} - {{ t.createdAt | date:'short' }}</li>
        } @empty {
          <li>No tienes tickets</li>
        }
      </ul>
      <button (click)="go(-1)" [disabled]="page() === 0">Anterior</button>
      <button (click)="go(1)" [disabled]="page() + 1 >= tickets.value().page.totalPages">Siguiente</button>
    }
  `
})
export class TicketList {
  private router = inject(Router);
  page = signal(0);                          // Página actual

  refresh() {
    if (this.page() === 0) {
      this.tickets.reload();      // Ya estás en la primera página: vuelve a consultar
    } else {
      this.page.set(0);           // Ir a la primera página consulta automáticamente
    }
  }

  // Se vuelve a consultar solo cuando cambia page()
  tickets = httpResource<TicketPage>(() => `/api/tickets?page=${this.page()}&size=5`);

  go(step: number) {
    this.page.update(p => p + step);         // Avanza o retrocede
  }

  logout() {
    localStorage.removeItem('token');        // Borra el token
    this.router.navigate(['/']);
  }
}
