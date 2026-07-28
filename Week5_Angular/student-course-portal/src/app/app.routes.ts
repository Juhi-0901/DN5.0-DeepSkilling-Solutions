import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: '',           loadComponent: () => import('./components/home/home.component').then(m => m.HomeComponent) },
  { path: 'courses',    loadComponent: () => import('./components/course-list/course-list.component').then(m => m.CourseListComponent) },
  { path: 'enroll',     canActivate: [authGuard],
                        loadComponent: () => import('./components/enrollment-form/enrollment-form.component').then(m => m.EnrollmentFormComponent) },
  { path: 'enroll-reactive', canActivate: [authGuard],
                        loadComponent: () => import('./components/reactive-enrollment/reactive-enrollment.component').then(m => m.ReactiveEnrollmentComponent) },
  { path: 'courses/:id',loadComponent: () => import('./components/course-detail/course-detail.component').then(m => m.CourseDetailComponent) },
  { path: '**',         loadComponent: () => import('./components/not-found/not-found.component').then(m => m.NotFoundComponent) }
];
