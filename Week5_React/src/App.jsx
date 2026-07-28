import React from 'react';
import { Routes, Route, Link } from 'react-router-dom';
import Home from './pages/Home';
import BooksPage from './pages/BooksPage';
import BlogPage from './pages/BlogPage';
import UsersPage from './pages/UsersPage';
import RegisterPage from './pages/RegisterPage';

export default function App() {
  return (
    <div style={{ padding: 16 }}>
      <nav style={{ display: 'flex', gap: 12, marginBottom: 20 }}>
        <Link to="/">Home</Link>
        <Link to="/books">Books</Link>
        <Link to="/blog">Blog</Link>
        <Link to="/users">Users</Link>
        <Link to="/register">Register</Link>
      </nav>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/books" element={<BooksPage />} />
        <Route path="/blog" element={<BlogPage />} />
        <Route path="/users" element={<UsersPage />} />
        <Route path="/register" element={<RegisterPage />} />
      </Routes>
    </div>
  );
}
