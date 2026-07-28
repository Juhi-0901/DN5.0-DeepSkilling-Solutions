import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';

/** HOL 4: Template-driven form + validation. */
@Component({
  selector: 'app-enrollment-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <h2>Enrollment (Template-Driven)</h2>
    <form #f="ngForm" (ngSubmit)="submit(f)" novalidate>
      <label>Student Name:
        <input name="name" [(ngModel)]="model.name" required minlength="3">
      </label>
      <div *ngIf="f.controls['name']?.invalid && f.controls['name']?.touched" class="err">
        name must be 3+ chars
      </div>

      <label>Email:
        <input name="email" type="email" [(ngModel)]="model.email" required email>
      </label>

      <label>Course:
        <select name="course" [(ngModel)]="model.course" required>
          <option value="">-- select --</option>
          <option value="ANG101">Angular Fundamentals</option>
          <option value="SPR201">Spring Boot Advanced</option>
        </select>
      </label>

      <button type="submit" [disabled]="f.invalid">Enroll</button>
    </form>
    <pre *ngIf="submitted">{{ submitted | json }}</pre>
  `,
  styles: [`label{display:block;margin:6px 0;} .err{color:red;font-size:.85rem;}`]
})
export class EnrollmentFormComponent {
  model = { name: '', email: '', course: '' };
  submitted: any = null;
  submit(f: NgForm) { if (f.valid) this.submitted = { ...this.model }; }
}
