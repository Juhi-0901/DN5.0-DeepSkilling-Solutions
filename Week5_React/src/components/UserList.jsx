import React, { useEffect, useState } from 'react';
import { fetchUsers } from '../services/api';

export default function UserList() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  useEffect(() => {
    fetchUsers().then(setUsers).catch(e => setError(e.message)).finally(() => setLoading(false));
  }, []);
  if (loading) return <p>Loading…</p>;
  if (error) return <p style={{ color: 'red' }}>Error: {error}</p>;
  return (
    <ul>{users.map(u => <li key={u.id}>{u.name} - {u.email}</li>)}</ul>
  );
}
