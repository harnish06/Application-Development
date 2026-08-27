import React, { useState } from "react";
import AddOrder from "./components/AddOrder";
import OrderList from "./components/OrderList";

function App() {
  const [refresh, setRefresh] = useState(false);

  const handleOrderAdded = () => {
    setRefresh((prev) => !prev);
  };

  return (
    <div className="App">
      <header>
        <h1>Online Food Order System</h1>
        <p>Online Food Ordering Portal</p>
      </header>

      <main>
        <AddOrder onOrderAdded={handleOrderAdded} />
        <OrderList refresh={refresh} />
      </main>
    </div>
  );
}

export default App;