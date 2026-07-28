export const greet = (name = 'World') => `Hello, ${name}!`;
export const getUserInfo = ({ name, email = 'n/a', age }) => `${name} <${email}> (${age})`;
export const merge = (...arrays) => [...new Set([].concat(...arrays))];
export class Book {
  constructor(title, author) { this.title = title; this.author = author; }
  summary() { return `${this.title} by ${this.author}`; }
}
export const fetchDelay = async (ms, value) => {
  await new Promise(r => setTimeout(r, ms));
  return value;
};
