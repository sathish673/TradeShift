import React, { useEffect, useState } from 'react';
import api from '../api/axiosConfig';

export default function Portfolio() {
  const [portfolios, setPortfolios] = useState([]);
  const [assets, setAssets] = useState([]);
  const [cashBalance, setCashBalance] = useState(0);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const userId = localStorage.getItem('userId');
    if (!userId) {
      alert("User not logged in!");
      setLoading(false);
      return;
    }

    // ✅ Fetch user's portfolio and cash balance
    api.get(`/portfolio/user/${userId}`)
      .then(async (res) => {
        const { cashBalance, portfolios } = res.data; // ✅ extract correctly
        setCashBalance(cashBalance || 0);
        setPortfolios(portfolios || []);

        if (portfolios && portfolios.length > 0) {
          const firstPortfolio = portfolios[0]; // take first portfolio
          // ✅ Fetch assets of this portfolio
          const assetRes = await api.get(`/portfolio/${firstPortfolio.id}/assets`);
          setAssets(assetRes.data);
        }
      })
      .catch(err => {
        console.error("Error fetching portfolio:", err);
        setPortfolios([]);
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <div className="card"><h3>Loading portfolio...</h3></div>;

  if (portfolios.length === 0) {
    return <div className="card"><h3>No portfolio data</h3></div>;
  }

  return (
    <div className="card">
      <div className="header-row flex items-center justify-between">
        <h2 className="text-xl font-semibold">Your Portfolio</h2>
        <div className="small">Cash Balance: ₹{cashBalance.toFixed(2)}</div>
      </div>

      <div className="mt-3 overflow-x-auto">
        <table className="min-w-full border-collapse border border-slate-300 text-sm text-left">
          <thead className="bg-slate-100">
            <tr>
              <th className="border border-slate-300 px-4 py-2 font-semibold text-slate-700">Symbol</th>
              <th className="border border-slate-300 px-4 py-2 font-semibold text-slate-700">Quantity</th>
              <th className="border border-slate-300 px-4 py-2 font-semibold text-slate-700">Purchase Price</th>
              <th className="border border-slate-300 px-4 py-2 font-semibold text-slate-700">Current Value</th>
            </tr>
          </thead>
          <tbody>
            {assets && assets.length > 0 ? (
              assets.map((a, i) => (
                <tr key={i} className="hover:bg-slate-50">
                  <td className="border border-slate-300 px-4 py-2">{a.symbol}</td>
                  <td className="border border-slate-300 px-4 py-2">{a.quantity}</td>
                  <td className="border border-slate-300 px-4 py-2">₹{a.purchasePrice?.toFixed(2)}</td>
                  <td className="border border-slate-300 px-4 py-2 text-green-600">
                    ₹{(a.quantity * (a.currentPrice || a.purchasePrice || 0)).toFixed(2)}
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="4" className="border border-slate-300 px-4 py-2 text-center text-slate-500">
                  No holdings yet.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

      <div className="mt-4 text-right font-semibold text-slate-700">
        Total Portfolio Value: ₹{assets.reduce((sum, a) => sum + (a.quantity * (a.purchasePrice || 0)), 0).toFixed(2)}
      </div>
    </div>
  );
}