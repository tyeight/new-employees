import React, { useState } from 'react'
import Login from './pages/Login'
import Register from './pages/Register'

export default function App() {
  const [mode, setMode] = useState<'login'|'register'>('login')
  return (
    <div className="app-container">
      <div className="card">
        <h1>New Employees</h1>
        <div className="tabs">
          <button className={mode==='login'?'active':''} onClick={() => setMode('login')} disabled={mode==='login'}>Login</button>
          <button className={mode==='register'?'active':''} onClick={() => setMode('register')} disabled={mode==='register'}>Cadastro</button>
        </div>
        {mode === 'login' ? <Login /> : <Register onDone={() => setMode('login')} />}
      </div>
    </div>
  )
}