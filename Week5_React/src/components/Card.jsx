import React from 'react';
import styles from '../styles/Card.module.css';

export default function Card({ title, children }) {
  return (
    <div className={styles.card}>
      <h4 className={styles.title}>{title}</h4>
      <div className={styles.body}>{children}</div>
    </div>
  );
}
