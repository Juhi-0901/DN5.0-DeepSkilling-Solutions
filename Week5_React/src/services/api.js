import axios from 'axios';

const client = axios.create({ baseURL: 'https://jsonplaceholder.typicode.com' });

export const fetchUsers = () => client.get('/users').then(r => r.data);
export const fetchUser  = id => client.get(`/users/${id}`).then(r => r.data);
export const createPost = post => client.post('/posts', post).then(r => r.data);
