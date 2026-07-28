import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

/** HOL 5: Reactive form with cross-field validation. */
@Component({
  selector: 'app-reactive-enrollment',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <h2>Enrollment (Reactive)</h2>
    <form [formGroup]="form" (ngSubmit)="submit()" novalidate>
      <label>Name:
        <input formControlName="name">
      </label>
      <div *ngIf="c('name').invalid && c('name').touched" class="err">
        {{ c('name').hasError('required') ? 'Required' : 'Min 3 chars' }}
      </div>

      <label>Email: <input formControlName="email" type="email"></label>
      <label>Course Code: <input formControlName="courseCode"></label>
      <label>Confirm: <input formControlName="confirmCourseCode"></label>
      <div *ngIf="form.hasError('mismatch') && form.touched" class="err">Codes do not match</div>

      <button type="submit" [disabled]="form.invalid">Enroll</button>
    </form>

    <pre *ngIf="submitted">{{ submitted | json }}</pre>
  `,
  styles: [`label{display:block;margin:6px 0;} .err{color:red;font-size:.85rem;}`]
})
export class ReactiveEnrollmentComponent {
  form: FormGroup;
  submitted: any = null;

  constructor(fb: FormBuilder) {
    this.form = fb.group({
      name: ['', [Validators.required, Validators.minLength(3)]],
      email: ['', [Validators.required, Validators.email]],
      courseCode: ['', Validators.required],
      confirmCourseCode: ['', Validators.required]
    }, { validators: this.match });
  }

  private match(group: any) {
    return group.get('courseCode').value === group.get('confirmCourseCode').value ? null : { mismatch: true };
  }

  c(name: string) { return this.form.controls[name]; }

  submit() { if (this.form.valid) this.submitted = this.form.value; }
}
