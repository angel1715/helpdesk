import { HttpClient } from '@angular/common/http';
import { Component, inject, output, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-ticket-form',                // Etiqueta para usarlo
  imports: [ReactiveFormsModule],
  template: `
    <form [formGroup]="form" (ngSubmit)="submit()">
      <input formControlName="title" placeholder="Título" maxlength="150">
      <textarea formControlName="description" placeholder="Descripción"></textarea>
      <select formControlName="priority">
        <option value="LOW">Baja</option>
        <option value="MEDIUM">Media</option>
        <option value="HIGH">Alta</option>
      </select>
      <button [disabled]="form.invalid || saving()">Crear ticket</button>
    </form>
    <p>{{ error() }}</p>
  `
})
export class TicketForm {
  private http = inject(HttpClient);
  created = output<void>();                   // Evento que escuchará la lista
  saving = signal(false);                     // Evita el doble envío
  error = signal('');

  form = inject(FormBuilder).nonNullable.group({
    title: ['', [Validators.required, Validators.maxLength(150)]],
    description: ['', Validators.required],
    priority: ['MEDIUM', Validators.required]
  });

  submit() {
    this.saving.set(true);
    this.error.set('');
    this.http.post('/api/tickets', this.form.getRawValue()).subscribe({  // POST
      next: () => {
        this.saving.set(false);
        this.form.reset();                    // Limpia el formulario
        this.created.emit();                  // Avisa a la lista
      },
      error: () => {
        this.saving.set(false);
        this.error.set('No se pudo crear el ticket');
      }
    });
  }
}
