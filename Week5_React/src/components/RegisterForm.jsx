import React, { useState } from 'react';

export default function RegisterForm() {
  const [form, setForm] = useState({ name: '', email: '', password: '' });
  const [submitted, setSubmitted] = useState(null);
  const change = e => setForm({ ...form, [e.target.name]: e.target.value });
  const submit = e => { e.preventDefault(); setSubmitted(form); };
  return (
    <form onSubmit={submit}>
      <label>Name: <input name="name" value={form.name} onChange={change} /></label><br />
      <label>Email: <input name="email" type="email" value={form.email} onChange={change} /></label><br />
      <label>Password: <input name="password" type="password" value={form.password} onChange={change} /></label><br />
      <button type="submit">Register</button>
      {submitted && <pre style={{ marginTop: 8 }}>{JSON.stringify(submitted, null, 2)}</pre>}
    </form>
  );
}
