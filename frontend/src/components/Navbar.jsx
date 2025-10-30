import React from 'react';
import { Link, useNavigate } from 'react-router-dom';

export default function Navbar() {
  const navigate = useNavigate();
  const token = localStorage.getItem('token');

  const logout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('userId'); // ✅ also clear stored user ID
    navigate('/login');
  };

  return (
    <div className="card flex items-center justify-between">
      {/* Left side — Logo */}
      <div className="flex items-center gap-4">
        <div className="text-teal-300 font-bold text-xl">TradeShift</div>
        <div className="text-sm text-slate-400">Simulated Trading</div>
      </div>

      {/* Right side — Navigation */}
      <div className="flex items-center gap-3">
        <Link to="/" className="text-slate-200 hover:text-teal-300">
          Market
        </Link>

        {token && (
          <>
            <Link to="/portfolio" className="text-slate-200 hover:text-teal-300">
              Portfolio
            </Link>
            <Link to="/trades" className="text-slate-200 hover:text-teal-300">
              Trades
            </Link>
            {/* 👇 NEW: Trade History link visible only when logged in */}
            <Link to="/history" className="text-slate-200 hover:text-teal-300">
              History
            </Link>
          </>
        )}

        {!token && (
          <>
            <Link to="/login" className="text-slate-200 hover:text-teal-300">
              Login
            </Link>
            <Link to="/register" className="text-slate-200 hover:text-teal-300">
              Register
            </Link>
          </>
        )}

        {token && (
          <button onClick={logout} className="btn link-btn text-slate-200 hover:text-red-400">
            Logout
          </button>
        )}
      </div>
    </div>
  );
}