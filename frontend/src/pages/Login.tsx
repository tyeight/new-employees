import React, { useState } from 'react'
import { login } from '../api'
import { toast } from 'react-toastify'

export default function Login() {
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [loading, setLoading] = useState(false)

  async function onSubmit(e: React.FormEvent) {
    e.preventDefault()
    setLoading(true)
    try {
      const res = await login(email, password)
      if (res.data?.success) {
        toast.success('Login autorizado')
      } else {
        toast.error(res.data?.message || 'Erro')
      }
    } catch (err: any) {
      toast.error(err.response?.data?.message || 'Erro')
    } finally {
      setLoading(false)
    }
  }

  return (
    <form onSubmit={onSubmit} className="form">
      <label className="label">
        Email
        <input className="input" type="email" value={email} onChange={e=>setEmail(e.target.value)} required />
      </label>
      <label className="label">
        Senha
        <input className="input" type="password" value={password} onChange={e=>setPassword(e.target.value)} required />
      </label>
      <button className="button primary" type="submit" disabled={loading}>{loading ? 'Entrando...' : 'Entrar'}</button>
    </form>
  )
}