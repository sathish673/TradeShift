import React, { useEffect, useState } from "react";
import api from "../api/axiosConfig";
import Spinner from "../components/Spinner";

export default function MarketData() {
  const [list, setList] = useState(null);

  useEffect(() => {
    api
      .get("/marketdata")
      .then((res) => setList(res.data))
      .catch((err) => {
        console.error("Error fetching market data:", err);
        setList([]);
      });
  }, []);

  return (
    <div className="card p-6 bg-slate-900 text-white shadow-lg rounded-lg">
      <div className="flex items-center justify-between mb-4">
        <h2 className="text-2xl font-semibold">📊 Market Data</h2>
      </div>

      {!list ? (
        <div className="flex justify-center items-center py-10">
          <Spinner />
        </div>
      ) : (
        <div className="overflow-x-auto">
          <table className="min-w-full border border-slate-700 rounded-lg">
            <thead className="bg-slate-800 text-white">
              <tr>
                <th className="py-3 px-4 text-left">Symbol</th>
                <th className="py-3 px-4 text-left">Last Price ($)</th>
                <th className="py-3 px-4 text-left">Daily High ($)</th>
                <th className="py-3 px-4 text-left">Daily Low ($)</th>
                <th className="py-3 px-4 text-left">Updated At</th>
              </tr>
            </thead>
            <tbody>
              {list.length > 0 ? (
                list.map((item, i) => (
                  <tr
                    key={i}
                    className="border-t border-slate-700 hover:bg-slate-800 transition"
                  >
                    <td className="py-2 px-4 font-medium">{item.symbol}</td>
                    <td className="py-2 px-4">
                      {item.lastPrice ? `$${item.lastPrice.toFixed(2)}` : "-"}
                    </td>
                    <td className="py-2 px-4">
                      {item.dailyHigh ? `$${item.dailyHigh.toFixed(2)}` : "-"}
                    </td>
                    <td className="py-2 px-4">
                      {item.dailyLow ? `$${item.dailyLow.toFixed(2)}` : "-"}
                    </td>
                    <td className="py-2 px-4 text-slate-400">
                      {item.updatedAt
                        ? new Date(item.updatedAt).toLocaleString()
                        : "-"}
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="5" className="text-center py-4 text-slate-400">
                    No market data available.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}