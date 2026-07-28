import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';

/** HOL 7: Functional route guard (v14+). */
export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const authed = !!localStorage.getItem('token') || true;  // demo - always allow
  if (!authed) { router.navigate(['/']); return false; }
  return true;
};
