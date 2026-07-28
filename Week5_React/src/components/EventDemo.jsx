import React, { useState } from 'react';

export default function EventDemo() {
  const [msg, setMsg] = useState('');
  const handleClick   = e => setMsg(`Clicked at (${e.clientX},${e.clientY})`);
  const handleSubmit  = e => { e.preventDefault(); setMsg('Form submitted!'); };
  const handleChange  = e => setMsg(`typed: ${e.target.value}`);
  return (
    <div>
      <button onClick={handleClick}>Click me</button>
      <form onSubmit={handleSubmit} style={{ marginTop: 8 }}>
        <input onChange={handleChange} placeholder="type here" />
        <button type="submit">Submit</button>
      </form>
      <p><strong>Event:</strong> {msg}</p>
    </div>
  );
}
