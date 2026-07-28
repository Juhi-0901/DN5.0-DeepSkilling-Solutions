import React from 'react';
export default function BookList({ books }) {
  return (
    <ul>
      {books.map(b => (
        <li key={b.id}>{b.title} - {b.author}</li>
      ))}
    </ul>
  );
}
