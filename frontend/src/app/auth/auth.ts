import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { tap } from 'rxjs';

@Injectable({ providedIn: 'root' })        // Una sola instancia en toda la app
export class AuthService {
  private http = inject(HttpClient);       // Para llamar a la API

  login(email: string, password: string) {
    return this.http
      .post<{ token: string }>('/api/auth/login', { email, password })
      .pipe(tap(res => localStorage.setItem('token', res.token)));  // Guarda el token
  }
}
