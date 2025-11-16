import React, { useState } from 'react'
import { register } from '../api'
import { toast } from 'react-toastify'

type Props = { onDone?: () => void }

export default function Register({ onDone }: Props) {
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [confirmPassword, setConfirmPassword] = useState('')
  const [loading, setLoading] = useState(false)

  async function onSubmit(e: React.FormEvent) {
    e.preventDefault()
    setLoading(true)
    if (password !== confirmPassword) {
      toast.error('As senhas não coincidem')
      setLoading(false)
      return
    }
    try {
      const res = await register(email, password, confirmPassword)
      if (res.data?.success) {
        toast.success('Cadastro realizado')
        onDone?.()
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
        <input className="input" type="password" value={password} onChange={e=>setPassword(e.target.value)} required minLength={6} />
      </label>
      <label className="label">
        Confirmar Senha
        <input className="input" type="password" value={confirmPassword} onChange={e=>setConfirmPassword(e.target.value)} required minLength={6} />
      </label>
      <button className="button primary" type="submit" disabled={loading}>{loading ? 'Cadastrando...' : 'Cadastrar'}</button>
    </form>
  )
}