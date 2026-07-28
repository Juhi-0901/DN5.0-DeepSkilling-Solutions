import React, { useState, useEffect } from 'react';

export default function CourseTimer() {
  const [seconds, setSeconds] = useState(0);
  useEffect(() => {
    const id = setInterval(() => setSeconds(s => s + 1), 1000);
    return () => clearInterval(id);
  }, []);
  return <p>Time spent on this course: <strong>{seconds}s</strong></p>;
}
