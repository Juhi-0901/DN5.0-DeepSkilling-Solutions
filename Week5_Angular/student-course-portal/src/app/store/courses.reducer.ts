import { createReducer, on } from '@ngrx/store';
import * as CoursesActions from './courses.actions';
import { Course } from '../models/course.model';

export interface CoursesState {
  courses: Course[];
  selectedId: number | null;
  loading: boolean;
  error: string | null;
}

export const initialState: CoursesState = { courses: [], selectedId: null, loading: false, error: null };

export const coursesReducer = createReducer(
  initialState,
  on(CoursesActions.loadCourses,        s => ({ ...s, loading: true, error: null })),
  on(CoursesActions.loadCoursesSuccess, (s, { courses }) => ({ ...s, loading: false, courses })),
  on(CoursesActions.loadCoursesFailure, (s, { error })  => ({ ...s, loading: false, error })),
  on(CoursesActions.selectCourse,       (s, { id })     => ({ ...s, selectedId: id })),
);
