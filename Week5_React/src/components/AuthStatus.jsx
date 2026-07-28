import React from 'react';
export default function AuthStatus({ isLoggedIn, username }) {
  if (isLoggedIn) return <div>Welcome back, <strong>{username}</strong>!</div>;
  return <div>Please log in.</div>;
}
