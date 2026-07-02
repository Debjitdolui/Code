import { HttpInterceptorFn } from '@angular/common/http';

/**
 * Auth Interceptor
 *
 * CURRENT: Uses X-User-Email header for user identification (no JWT yet).
 * FUTURE:  Will switch to Authorization: Bearer <token> when JWT is enabled in backend.
 *
 * To upgrade to JWT:
 *   1. Remove the X-User-Email header logic
 *   2. Uncomment the Authorization Bearer header
 *   3. Update AuthService to store/retrieve JWT token
 */
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('token');
  const userEmail = localStorage.getItem('userEmail');

  let headers = req.headers;

  // CURRENT AUTH: X-User-Email header (backend uses this to identify user)
  if (userEmail) {
    headers = headers.set('X-User-Email', userEmail);
  }

  // FUTURE JWT AUTH: Uncomment when backend enables JWT
  // if (token) {
  //   headers = headers.set('Authorization', `Bearer ${token}`);
  // }

  const clonedReq = req.clone({ headers });
  return next(clonedReq);
};
