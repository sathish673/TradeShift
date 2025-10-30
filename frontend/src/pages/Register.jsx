import React, { useState } from 'react'
import api from '../api/axiosConfig'
import { useNavigate } from 'react-router-dom'
import { toast } from '../utils/toast'

export default function Register() {
  const [email, setEmail] = useState('')
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const navigate = useNavigate()

  const handleSubmit = async (e) => {
    e.preventDefault()
    try {
      // send email + username + password to backend
      await api.post('/auth/register', { email, username, password })
      toast('success', 'Registration successful')
      navigate('/login')
    } catch (err) {
      console.error(err)
      toast('error', 'Registration failed')
    }
  }

  return (
    <div className="min-h-[70vh] flex items-center justify-center">
      <div className="card w-full max-w-md">
        <h2 className="text-2xl font-semibold mb-2">Create an Account</h2>
        <p className="text-sm text-slate-400 mb-4">Register to start trading on TradeShift.</p>
        <form className="flex flex-col gap-3" onSubmit={handleSubmit}>
          <input
            className="input"
            placeholder="Email"
            type="email"
            required
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
          <input
            className="input"
            placeholder="Username"
            required
            value={username}
            onChange={(e) => setUsername(e.target.value)}
          />
          <input
            className="input"
            type="password"
            placeholder="Password"
            required
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
          <div className="flex justify-end mt-2">
            <button className="btn btn-primary" type="submit">
              Register
            </button>
          </div>
        </form>
      </div>
    </div>
  )
}