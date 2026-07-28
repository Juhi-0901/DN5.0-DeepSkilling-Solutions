import React, { useState } from 'react';

const initial = { username: '', email: '', password: '' };

export default function ValidatedForm() {
  const [form, setForm] = useState(initial);
  const [errors, setErrors] = useState({});
  const validate = f => {
    const errs = {};
    if (f.username.length < 3) errs.username = 'Username must be at least 3 chars';
    if (!/^[^@]+@[^@]+\.[^@]+$/.test(f.email)) errs.email = 'Invalid email';
    if (f.password.length < 8) errs.password = 'Password must be 8+ chars';
    return errs;
  };
  const change = e => setForm({ ...form, [e.target.name]: e.target.value });
  const submit = e => {
    e.preventDefault();
    const errs = validate(form);
    setErrors(errs);
    if (Object.keys(errs).length === 0) alert('Form is valid: ' + JSON.stringify(form));
  };
  return (
    <form onSubmit={submit} noValidate>
      <div><label>Username: <input name="username" value={form.username} onChange={change} /></label>
        {errors.username && <span style={{ color: 'red' }}> {errors.username}</span>}</div>
      <div><label>Email: <input name="email" value={form.email} onChange={change} /></label>
        {errors.email && <span style={{ color: 'red' }}> {errors.email}</span>}</div>
      <div><label>Password: <input name="password" type="password" value={form.password} onChange={change} /></label>
        {errors.password && <span style={{ color: 'red' }}> {errors.password}</span>}</div>
      <button type="submit">Submit</button>
    </form>
  );
}
