import { Component } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';

/** HOL 1 - Root standalone component. */
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <header>
      <h1>Student Course Portal</h1>
      <nav>
        <a routerLink="/" routerLinkActive="active" [routerLinkActiveOptions]="{exact:true}">Home</a>
        <a routerLink="/courses" routerLinkActive="active">Courses</a>
        <a routerLink="/enroll" routerLinkActive="active">Enroll (Template)</a>
        <a routerLink="/enroll-reactive" routerLinkActive="active">Enroll (Reactive)</a>
      </nav>
    </header>
    <main>
      <router-outlet></router-outlet>
    </main>
  `,
  styles: [`
    header { padding: 1rem; background:#1976d2; color:#fff; }
    nav a { color:#fff; margin-right: 1rem; text-decoration:none; }
    nav a.active { text-decoration: underline; }
    main { padding: 1rem; }
  `]
})
export class AppComponent { title = 'student-course-portal'; }
