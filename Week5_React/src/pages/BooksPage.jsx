import React from 'react';
import BookDetails from '../components/BookDetails';
import BooksList from '../components/BooksList';
import Card from '../components/Card';

export default function BooksPage() {
  return (
    <div>
      <Card title="HOL 2 - Class Component"><BookDetails /></Card>
      <br /><Card title="HOL 10/13 - Lists"><BooksList /></Card>
    </div>
  );
}
