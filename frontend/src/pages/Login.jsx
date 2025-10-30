import React, { useState } from 'react';
import api from '../api/axiosConfig';
import { useNavigate } from 'react-router-dom';
import { toast } from '../utils/toast';

export default function Login() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await api.post('/auth/login', { username, password });

      // Save JWT token
      const token = res.data.token || res.data.jwt || res.data;
      localStorage.setItem('token', token);

      // Save userId for trade actions
      if (res.data.userId || res.data.id) {
        localStorage.setItem('userId', res.data.userId || res.data.id);
      }

      toast('success', 'Login successful');
      navigate('/portfolio');
    } catch (err) {
      console.error(err);
      toast('error', 'Login failed');
    }
  };

  return (
    <div className="min-h-[70vh] flex items-center justify-center">
      <div className="card w-full max-w-md">
        <h2 className="text-2xl font-semibold mb-2">Login to TradeShift</h2>
        <p className="text-sm text-slate-400 mb-4">
          Enter your credentials to access your portfolio.
        </p>
        <form className="flex flex-col gap-3" onSubmit={handleSubmit}>
          <input
            className="input"
            placeholder="Username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
          />
          <input
            className="input"
            type="password"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
          <div className="flex justify-end mt-2">
            <button className="btn btn-primary" type="submit">
              Login
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}