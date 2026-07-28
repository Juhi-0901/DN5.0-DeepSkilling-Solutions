import React from 'react';

export default function BlogPost({ title, content, author }) {
  return (
    <article style={{ borderBottom: '1px solid #ddd', padding: '12px 0' }}>
      <h3>{title}</h3>
      <p>{content}</p>
      <small>by {author}</small>
    </article>
  );
}
