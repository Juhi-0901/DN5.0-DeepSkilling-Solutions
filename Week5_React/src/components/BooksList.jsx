import React, { useState } from 'react';

const initial = [
  { id: 1, title: 'Effective Java', author: 'Joshua Bloch' },
  { id: 2, title: 'Clean Code', author: 'Robert Martin' },
  { id: 3, title: 'The Pragmatic Programmer', author: 'Hunt & Thomas' },
];

export default function BooksList() {
  const [books, setBooks] = useState(initial);
  const remove = id => setBooks(bs => bs.filter(b => b.id !== id));
  return (
    <div>
      <h3>Books</h3>
      <ul>
        {books.map(b => (
          <li key={b.id}>
            {b.title} - <em>{b.author}</em>{' '}
            <button onClick={() => remove(b.id)}>Remove</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
