import React from 'react';
import StocksTable from "./components/StocksTable";
import './App.css';
import ChessTable from "./components/ChessTable";

function App() {
  return (
    <div className="App">
        <h1>Task #2</h1>
        <StocksTable />
        <h1>Task #3</h1>
        <ChessTable size={8} />
    </div>
  );
}

export default App;
