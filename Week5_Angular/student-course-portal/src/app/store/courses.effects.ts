import { Injectable, inject } from '@angular/core';
import { Actions, createEffect, ofType } from '@ngrx/effects';
import { catchError, map, mergeMap, of } from 'rxjs';
import * as CoursesActions from './courses.actions';
import { CourseService } from '../services/course.service';

@Injectable()
export class CoursesEffects {
  private actions$ = inject(Actions);
  private svc = inject(CourseService);

  loadCourses$ = createEffect(() =>
    this.actions$.pipe(
      ofType(CoursesActions.loadCourses),
      mergeMap(() => this.svc.getCourses().pipe(
        map(courses => CoursesActions.loadCoursesSuccess({ courses })),
        catchError(err => of(CoursesActions.loadCoursesFailure({ error: err.message })))
      ))
    )
  );
}
