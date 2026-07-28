import React from 'react';
import Card from '../components/Card';
import Counter from '../components/Counter';
import CourseTimer from '../components/CourseTimer';
import ThemedButton from '../components/ThemedButton';
import AuthStatus from '../components/AuthStatus';
import EventDemo from '../components/EventDemo';

export default function Home() {
  return (
    <div>
      <h2>Week 5 - React Hands-On</h2>
      <Card title="HOL 4 - Lifecycle Hooks"><CourseTimer /></Card>
      <br /><Card title="HOL 8 - State"><Counter /></Card>
      <br /><Card title="HOL 12 - Conditional"><AuthStatus isLoggedIn={true} username="Raktim" /></Card>
      <br /><Card title="HOL 11 - Events"><EventDemo /></Card>
      <br /><Card title="HOL 14 - Context"><ThemedButton /></Card>
    </div>
  );
}
