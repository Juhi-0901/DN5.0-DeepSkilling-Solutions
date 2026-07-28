import React from 'react';
import BlogPost from '../components/BlogPost';

export default function BlogPage() {
  return (
    <div>
      <h2>Blog</h2>
      <BlogPost title="Getting Started" content="React is a UI library..." author="Raktim" />
      <BlogPost title="State & Props" content="props flow down, state is local..." author="Juhi" />
    </div>
  );
}
