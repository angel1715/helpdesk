import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { tap } from 'rxjs';

@Injectable({ providedIn: 'root' })        // Una sola instancia en toda la app
export class AuthService {
  private http = inject(HttpClient);// Para llamar a la API

  isStaff(): boolean {
    const token = localStorage.getItem('token');
    if (!token) return false;
    const payload = token.split('.')[1]               // Un JWT es cabecera.datos.firma
      .replace(/-/g, '+').replace(/_/g, '/');         // Ajusta el formato base64url
    const role = JSON.parse(atob(payload)).role;      // Decodifica y lee el rol
    return role === 'AGENT' || role === 'ADMIN';
  }

  login(email: string, password: string) {
    return this.http
      .post<{ token: string }>('/api/auth/login', { email, password })
      .pipe(tap(res => localStorage.setItem('token', res.token)));  // Guarda el token
  }
}
