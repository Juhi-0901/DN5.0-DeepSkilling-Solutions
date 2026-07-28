import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';

/** HOL 1: first component. HOL 2: bindings + lifecycle. */
@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule],
  template: `
    <section>
      <h2>Welcome, {{ studentName }}!</h2>
      <p>Today is {{ today | date:'fullDate' }}</p>

      <!-- Property binding -->
      <img [src]="avatarUrl" [alt]="studentName" width="80">

      <!-- Event binding -->
      <button (click)="incrementViews()">Click me ({{ views }})</button>

      <!-- Two-way binding via ngModel would live in a forms module; here we use input events -->
      <input [value]="studentName" (input)="updateName($any($event.target).value)" />

      <p *ngIf="views > 5" class="notice">You clicked more than 5 times!</p>
    </section>
  `,
  styles: [`.notice { color: green; font-weight: 600; }`]
})
export class HomeComponent implements OnInit, OnDestroy {
  studentName = 'Raktim';
  today = new Date();
  avatarUrl = 'https://i.pravatar.cc/80?u=raktim';
  views = 0;
  private timerId: any;

  ngOnInit() {
    console.log('HomeComponent initialized');
    this.timerId = setInterval(() => this.today = new Date(), 1000);
  }

  ngOnDestroy() { clearInterval(this.timerId); }

  incrementViews() { this.views += 1; }
  updateName(v: string) { this.studentName = v || 'Student'; }
}
