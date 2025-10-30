import React, { useEffect, useState } from "react";
import api from "../api/axiosConfig";

export default function TradeHistory() {
  const [transactions, setTransactions] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const userId = localStorage.getItem("userId");
    if (!userId) {
      alert("User not logged in!");
      setLoading(false);
      return;
    }

    api
      .get(`/trades/history/${userId}`)
      .then((res) => setTransactions(res.data))
      .catch((err) => {
        console.error("Error fetching trade history:", err);
        setTransactions([]);
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading)
    return (
      <div className="card">
        <h3>Loading trade history...</h3>
      </div>
    );

  if (transactions.length === 0)
    return (
      <div className="card">
        <h3>No transactions found.</h3>
      </div>
    );

  return (
    <div className="card">
      <h2 className="text-2xl font-bold mb-4 bg-gradient-to-r from-teal-400 to-blue-500 text-transparent bg-clip-text">
  Trade History
</h2>
      <div className="overflow-x-auto">
        <table className="min-w-full border border-slate-300 text-sm text-left bg-white">
          <thead className="bg-slate-200 text-slate-900">
            <tr>
              <th className="border px-4 py-2">Symbol</th>
              <th className="border px-4 py-2">Quantity</th>
              <th className="border px-4 py-2">Price (₹)</th>
              <th className="border px-4 py-2">Type</th>
              <th className="border px-4 py-2">Executed At</th>
            </tr>
          </thead>
          <tbody>
            {transactions.map((tx, index) => (
              <tr
                key={index}
                className="transition-colors duration-200 hover:bg-blue-100 text-slate-800"
              >
                <td className="border px-4 py-2 font-medium">{tx.symbol}</td>
                <td className="border px-4 py-2">{tx.quantity}</td>
                <td className="border px-4 py-2 font-semibold text-blue-800">
                  ₹{tx.price.toFixed(2)}
                </td>
                <td className="border px-4 py-2">
                  <span
                    className={`px-3 py-1 rounded-full text-white font-semibold text-xs ${
                      tx.type === "BUY" ? "bg-green-500" : "bg-red-500"
                    }`}
                  >
                    {tx.type}
                  </span>
                </td>
                <td className="border px-4 py-2 text-slate-700">
                  {new Date(tx.executedAt).toLocaleString()}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
