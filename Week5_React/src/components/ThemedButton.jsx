import React from 'react';
import { useTheme } from '../context/ThemeContext';

export default function ThemedButton() {
  const { theme, toggle } = useTheme();
  return (
    <button
      onClick={toggle}
      style={{
        background: theme === 'light' ? '#fff' : '#222',
        color: theme === 'light' ? '#222' : '#fff',
        padding: '8px 16px',
        border: '1px solid #666',
      }}
    >
      Toggle theme (currently {theme})
    </button>
  );
}
