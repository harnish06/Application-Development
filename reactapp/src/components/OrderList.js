import React, { useEffect, useState } from "react";
import api from "../utils/api";

function OrderList({ refresh }) {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    let isMounted = true;

    const fetchOrders = async () => {
      const response = await api.get("/orders");
      if (isMounted) {
        setOrders(Array.isArray(response.data) ? response.data : []);
      }
    };

    fetchOrders();

    return () => {
      isMounted = false;
    };
  }, [refresh]);

  const handleDelete = async (id) => {
    await api.delete(`/orders/${id}`);
    setOrders((previous) => previous.filter((order) => order.id !== id));
  };

  return (
    <section>
      <h2>All Orders</h2>
      <ul>
        {orders.map((order) => (
          <li key={order.id}>
            <p>{order.restaurantName}</p>
            <p>{order.menuItemName}</p>
            <p>{order.orderStatus}</p>
            <button type="button" onClick={() => handleDelete(order.id)}>
              Delete
            </button>
          </li>
        ))}
      </ul>
    </section>
  );
}

export default OrderList;
