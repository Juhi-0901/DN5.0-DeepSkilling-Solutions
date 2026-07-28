import React from 'react';

export default function UserCard({ name, role, email }) {
  return (
    <div style={{ padding: 8, border: '1px solid #e2e8f0', borderRadius: 4, marginBottom: 8 }}>
      <strong>{name}</strong> <em>({role})</em><br />
      <span>{email}</span>
    </div>
  );
}
