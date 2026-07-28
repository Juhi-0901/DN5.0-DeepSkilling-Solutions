import { createFeatureSelector, createSelector } from '@ngrx/store';
import { CoursesState } from './courses.reducer';

export const selectCoursesState = createFeatureSelector<CoursesState>('courses');
export const selectAllCourses   = createSelector(selectCoursesState, s => s.courses);
export const selectLoading      = createSelector(selectCoursesState, s => s.loading);
export const selectSelectedId   = createSelector(selectCoursesState, s => s.selectedId);
export const selectSelectedCourse = createSelector(selectAllCourses, selectSelectedId,
    (courses, id) => id ? courses.find(c => c.id === id) ?? null : null);
