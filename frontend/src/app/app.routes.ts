import { Routes } from '@angular/router';
import { authGuard } from './auth/auth-guard';
import { Login } from './auth/login';
import { TicketList } from './tickets/ticket-list';

export const routes: Routes = [
  { path: '', component: Login },
  { path: 'tickets', component: TicketList, canActivate: [authGuard] }  // Ruta protegida
];
