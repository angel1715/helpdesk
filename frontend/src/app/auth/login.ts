import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from './auth';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule],
  template: `
<main class="container narrow">
    <h1>HelpDesk</h1>
    <form [formGroup]="form" (ngSubmit)="submit()">
      <input type="email" formControlName="email" placeholder="Correo">
      <input type="password" formControlName="password" placeholder="Contraseña">
      <button [disabled]="form.invalid">Entrar</button>
    </form>
    <p>{{ message() }}</p>
    </main>
  `
})
export class Login {
  private auth = inject(AuthService);
  private router = inject(Router);
  message = signal('');                      // Al cambiar, la pantalla se actualiza
  form = inject(FormBuilder).nonNullable.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', Validators.required]
  });

  submit() {
    const { email, password } = this.form.getRawValue();   // Lee el formulario
    this.auth.login(email, password).subscribe({           // Envía la petición
      next: () => this.router.navigate(['/tickets']),
      error: () => this.message.set('No se pudo iniciar sesión')
    });
  }
}
