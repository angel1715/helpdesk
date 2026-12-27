import { DatePipe } from '@angular/common';
import { httpResource , HttpClient} from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { TicketPage } from './ticket';
import { TicketForm } from './ticket-form';
import { AuthService } from '../auth/auth';

const NEXT: Record<string, string[]> = {       // Mismas reglas que TicketStatus.java
  OPEN: ['IN_PROGRESS', 'CLOSED'],
  IN_PROGRESS: ['OPEN', 'RESOLVED'],
  RESOLVED: ['IN_PROGRESS', 'CLOSED'],
  CLOSED: []
};

@Component({
  selector: 'app-ticket-list',
  imports: [DatePipe, TicketForm],                       // Para dar formato a fechas
  template: `
    <main class="container">
    <header class="header">
  <h1>Tickets</h1>
  <button (click)="logout()">Salir</button>
</header>
    <app-ticket-form (created)="refresh()" />
    <p>{{ error() }}</p>

    @if (tickets.isLoading()) {
      <p>Cargando...</p>
    } @else if (tickets.error()) {
      <p>No se pudieron cargar. Vuelve a iniciar sesión.</p>
    } @else if (tickets.hasValue()) {
      <ul>
        @for (t of tickets.value().content; track t.id) {
          <li>
  <h3>{{ t.title }}</h3>
  <span class="badge">{{ t.status }}</span>
  <span class="badge" [class]="t.priority">{{ t.priority }}</span>  <!-- Agrega LOW, MEDIUM o HIGH -->
  <small>{{ t.createdAt | date:'short' }}</small>
  @if (isStaff) {
    <div class="actions">
  @for (s of next[t.status]; track s) {
    <button (click)="changeStatus(t.id, s)">Pasar a {{ s }}</button>
  }
</div>
  }
</li>
        } @empty {
          <li>No tienes tickets</li>
        }
      </ul>
      <div class="actions">
  <button (click)="go(-1)" [disabled]="page() === 0">Anterior</button>
  <button (click)="go(1)" [disabled]="page() + 1 >= tickets.value().page.totalPages">Siguiente</button>
</div>
    }
    </main>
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

  private http = inject(HttpClient);
  isStaff = inject(AuthService).isStaff();
  next = NEXT;
  error = signal('');

  changeStatus(id: number, status: string) {
    this.error.set('');
    this.http.patch(`/api/tickets/${id}/status`, { status }).subscribe({  // PATCH
      next: () => this.tickets.reload(),                  // Actualiza la lista
      error: () => {
        this.error.set('No se pudo cambiar el estado');
        this.tickets.reload();                            // Quizá otro agente lo cambió
      }
    });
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
