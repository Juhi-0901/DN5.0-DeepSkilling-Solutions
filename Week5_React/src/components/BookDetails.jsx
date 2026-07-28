import React, { Component } from 'react';

export default class BookDetails extends Component {
  constructor(props) {
    super(props);
    this.state = { book: { title: 'Effective Java', author: 'Joshua Bloch', year: 2018 } };
  }
  render() {
    const { book } = this.state;
    return (
      <div className="book-details">
        <h3>{book.title}</h3>
        <p>Author: {book.author}</p>
        <p>Year: {book.year}</p>
      </div>
    );
  }
}
