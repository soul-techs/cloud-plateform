'use client'

import {useEffect, useState} from "react";

export default function Home() {
  const [message, setMessage] = useState('Chargement...');
  const [health, setHealth] = useState('...');

  useEffect(() => {
    fetch('http://localhost:8080/')
        .then(res => res.json())
    .then(data => setMessage(data.message))
        .catch(err => setMessage('Erreur: '+ err.message))

    fetch('http://localhost:8080/health')
        .then(res => res.json())
        .then(data => setHealth(data.status))
    .catch(err => setHealth('Erreur: '))

  }, [])

  return (
      <main className="flex min-h-screen flex-col items-center justify-center p-24">
        <h1 className="text-4xl font-bold">Myriade Web</h1>
        <p className="mt-4">API: {message}</p>
        <p className="mt-2">Health: {health}</p>
      </main>
  )
}