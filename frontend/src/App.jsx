import React from "react";
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import Navbar from "./components/Navbar";
import Login from "./pages/Login";
import Register from "./pages/Register";
import MarketData from "./pages/MarketData";
import Portfolio from "./pages/Portfolio";
import Trades from "./pages/Trades";
import TradeHistory from "./pages/TradeHistory";

export default function App() {
  return (
    <BrowserRouter>
      <div className="container mx-auto p-6">
        {/* Global Navbar */}
        <Navbar />

        {/* Main Page Content */}
        <div className="mt-6 space-y-6">
          <Routes>
            {/* Redirect home to Market Data */}
            <Route path="/" element={<Navigate to="/marketdata" replace />} />

            {/* Public Routes */}
            <Route path="/marketdata" element={<MarketData />} />
            <Route path="/login" element={<Login />} />
            <Route path="/register" element={<Register />} />

            {/* Protected Routes (require login) */}
            <Route path="/portfolio" element={<Portfolio />} />
            <Route path="/trades" element={<Trades />} />

            {/* Fallback route for unknown URLs */}
            <Route
              path="*"
              element={
                <div className="text-center mt-10 text-gray-400">
                  <h2 className="text-2xl font-semibold">404 - Page Not Found</h2>
                  <p className="mt-2">The page you’re looking for doesn’t exist.</p>
                </div>
              }
            />
            <Route path="/history" element={<TradeHistory />} />
          </Routes>
        </div>
      </div>
    </BrowserRouter>
  );
}