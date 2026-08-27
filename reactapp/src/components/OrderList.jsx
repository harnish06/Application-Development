// import React, { useEffect, useState } from "react";
// import api from "../utils/api";

// function OrderList({ refresh }) {
//   const [orders, setOrders] = useState([]);

//   const fetchOrders = async () => {
//     try {
//       const response = await api.get("/orders");

//       setOrders(Array.isArray(response.data) ? response.data : []);
//     } catch (error) {
//       console.error("Error fetching orders:", error);
//       setOrders([]);
//     }
//   };

//   useEffect(() => {
//     fetchOrders();
//   }, [refresh]);

//   const handleDelete = async (id) => {
//     try {
//       await api.delete(`/orders/${id}`);

//       setOrders((previousOrders) =>
//         previousOrders.filter((order) => order.id !== id)
//       );
//     } catch (error) {
//       console.error("Error deleting order:", error);
//     }
//   };

//   return (
//     <div className="order-list">
//       <h2>All Orders</h2>

//       <ul>
//         {orders.map((order) => (
//           <li key={order.id}>
//             <div>
//               <strong>{order.restaurantName}</strong>

//               <div>{order.menuItemName}</div>

//               {order.quantity !== undefined && (
//                 <div>Quantity: {order.quantity}</div>
//               )}

//               <div>{order.orderStatus}</div>
//             </div>

//             <button
//               type="button"
//               onClick={() => handleDelete(order.id)}
//               aria-label={`Delete ${order.menuItemName}`}
//             >
//               Delete
//             </button>
//           </li>
//         ))}
//       </ul>
//     </div>
//   );
// }

// export default OrderList;
import React, { useEffect, useState } from "react";
import api from "../utils/api";

function OrderList({ refresh }) {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    let isMounted = true;

    const fetchOrders = async () => {
      try {
        const res = await api.get("/orders");
        if (isMounted) {
          setOrders(res.data || []);
        }
      } catch (err) {
        console.error("Failed to fetch orders:", err);
      }
    };

    fetchOrders();

    return () => {
      isMounted = false;
    };
  }, [refresh]);

  const handleDelete = async (id) => {
    try {
      await api.delete(`/orders/${id}`);
      setOrders((prev) => prev.filter((order) => order.id !== id));
    } catch (err) {
      console.error("Failed to delete order:", err);
    }
  };

  return (
    <div>
      <h2>All Orders</h2>
      <ul>
        {orders.map((order) => (
          <li key={order.id}>
            <span>{order.menuItemName}</span> - <span>{order.restaurantName}</span> -{" "}
            <span>Qty: {order.quantity}</span> - <span>{order.orderStatus}</span>
            <button onClick={() => handleDelete(order.id)}>Delete</button>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default OrderList;