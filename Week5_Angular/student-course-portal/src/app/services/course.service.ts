import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { Course } from '../models/course.model';

/** HOL 6: Injectable service. HOL 8: HTTP integration. */
@Injectable({ providedIn: 'root' })
export class CourseService {
  private http = inject(HttpClient);
  private base = 'http://localhost:3000/courses';   // json-server

  private mock: Course[] = [
    { id: 1, code: 'ANG101', title: 'Angular Fundamentals', credits: 4, price: 2000, instructor: 'Dr. Rao',    active: true  },
    { id: 2, code: 'SPR201', title: 'Spring Boot Advanced', credits: 4, price: 2500, instructor: 'Prof. Iyer', active: true  },
    { id: 3, code: 'DBI301', title: 'Database Indexing',    credits: 3, price: 1800, instructor: 'Dr. Menon',  active: false },
  ];

  getCourses(): Observable<Course[]> {
    // Return local mock; swap for this.http.get<Course[]>(this.base) when json-server is running.
    return of(this.mock);
  }

  getCourse(id: number): Observable<Course | undefined> {
    return of(this.mock.find(c => c.id === id));
  }
}
