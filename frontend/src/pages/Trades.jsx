import { useState } from "react";
import api from "../api/axiosConfig";

export default function TradeForm() {
  const [symbol, setSymbol] = useState("");
  const [quantity, setQuantity] = useState("");
  const [price, setPrice] = useState("");
  const [tradeType, setTradeType] = useState("BUY"); // BUY or SELL

  const handleTrade = async (e) => {
    e.preventDefault();

    const userId = localStorage.getItem("userId");
    if (!userId) {
      alert("User not logged in!");
      return;
    }

    try {
      const endpoint = tradeType === "BUY" ? "/trades/buy" : "/trades/sell";

      const response = await api.post(endpoint, {
        userId: parseInt(userId),
        symbol: symbol.trim(),
        quantity: parseInt(quantity),
        price: parseFloat(price),
      });

      alert(`${tradeType} order executed successfully!`);
      console.log("Trade response:", response.data);

      // reset form
      setSymbol("");
      setQuantity("");
      setPrice("");
    } catch (error) {
      console.error(`${tradeType} failed:`, error);
      alert(`${tradeType} failed. Please check your balance or inputs.`);
    }
  };

  return (
    <div className="min-h-[70vh] flex items-center justify-center">
      <div className="card w-full max-w-md p-6">
        <h2 className="text-2xl font-semibold mb-4 text-center">
          {tradeType === "BUY" ? "Buy Stocks" : "Sell Stocks"}
        </h2>

        {/* Toggle buttons */}
        <div className="flex justify-center gap-3 mb-4">
          <button
            type="button"
            onClick={() => setTradeType("BUY")}
            className={`px-4 py-2 rounded-lg font-semibold border transition-colors duration-200 ${
              tradeType === "BUY"
                ? "bg-green-600 text-white border-green-700 shadow-lg"
                : "bg-white text-green-700 border-green-400 hover:bg-green-50"
            }`}
          >
            Buy
          </button>

          <button
            type="button"
            onClick={() => setTradeType("SELL")}
            className={`px-4 py-2 rounded-lg font-semibold border transition-colors duration-200 ${
              tradeType === "SELL"
                ? "bg-red-600 text-white border-red-700 shadow-lg"
                : "bg-white text-red-700 border-red-400 hover:bg-red-50"
            }`}
          >
            Sell
          </button>
        </div>

        <form className="flex flex-col gap-3" onSubmit={handleTrade}>
          <input
            className="input border p-2 rounded-md"
            placeholder="Symbol (e.g. AAPL)"
            value={symbol}
            onChange={(e) => setSymbol(e.target.value)}
            required
          />
          <input
            className="input border p-2 rounded-md"
            type="number"
            placeholder="Quantity"
            value={quantity}
            onChange={(e) => setQuantity(e.target.value)}
            required
          />
          <input
            className="input border p-2 rounded-md"
            type="number"
            placeholder="Price"
            value={price}
            onChange={(e) => setPrice(e.target.value)}
            required
          />

          <div className="flex justify-end mt-2">
            <button
              className={`px-5 py-2 rounded-lg font-semibold transition-colors duration-200 ${
                tradeType === "BUY"
                  ? "bg-green-600 hover:bg-green-700 text-white"
                  : "bg-red-600 hover:bg-red-700 text-white"
              }`}
              type="submit"
            >
              {tradeType}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
