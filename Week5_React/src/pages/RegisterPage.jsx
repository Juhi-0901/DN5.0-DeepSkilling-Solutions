import React from 'react';
import RegisterForm from '../components/RegisterForm';
import ValidatedForm from '../components/ValidatedForm';
import Card from '../components/Card';

export default function RegisterPage() {
  return (
    <div>
      <Card title="HOL 15 - Basic Form"><RegisterForm /></Card>
      <br /><Card title="HOL 16 - Form with Validation"><ValidatedForm /></Card>
    </div>
  );
}
