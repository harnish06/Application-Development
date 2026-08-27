// import React, { useState } from "react";
// import api from "../utils/api";

// const initialForm = {
//   restaurantName: "",
//   cuisineType: "",
//   menuItemName: "",
//   menuItemDescription: "",
//   menuItemPrice: "",
//   quantity: "",
//   orderStatus: "",
// };

// function AddOrder({ onOrderAdded }) {
//   const [formData, setFormData] = useState(initialForm);

//   const handleChange = (event) => {
//     const { name, value } = event.target;

//     setFormData((previous) => ({
//       ...previous,
//       [name]: value,
//     }));
//   };

//   const handleSubmit = async (event) => {
//     event.preventDefault();

//     // Prevent submitting an incomplete form
//     const hasEmptyField = Object.values(formData).some(
//       (value) => value.trim() === ""
//     );

//     if (hasEmptyField) {
//       return;
//     }

//     const order = {
//       ...formData,
//       menuItemPrice: parseFloat(formData.menuItemPrice),
//       quantity: parseInt(formData.quantity, 10),
//     };

//     try {
//       await api.post("/orders", order);

//       // Reset form after successful submission
//       setFormData(initialForm);

//       // Tell App that a new order was added
//       if (typeof onOrderAdded === "function") {
//         onOrderAdded();
//       }
//     } catch (error) {
//       console.error("Error adding order:", error);
//     }
//   };

//   return (
//     <div className="add-order">
//       <h2>Add Order</h2>

//       <form onSubmit={handleSubmit}>
//         <input
//           type="text"
//           name="restaurantName"
//           placeholder="Restaurant Name"
//           value={formData.restaurantName}
//           onChange={handleChange}
//         />

//         <input
//           type="text"
//           name="cuisineType"
//           placeholder="Cuisine Type"
//           value={formData.cuisineType}
//           onChange={handleChange}
//         />

//         <input
//           type="text"
//           name="menuItemName"
//           placeholder="Menu Item Name"
//           value={formData.menuItemName}
//           onChange={handleChange}
//         />

//         <input
//           type="text"
//           name="menuItemDescription"
//           placeholder="Item Description"
//           value={formData.menuItemDescription}
//           onChange={handleChange}
//         />

//         <input
//           type="number"
//           name="menuItemPrice"
//           placeholder="Price"
//           value={formData.menuItemPrice}
//           onChange={handleChange}
//           step="any"
//         />
//        <input
//           type="number"
//           name="quantity"
//           placeholder="Quantity"
//           value={formData.quantity}
//           onChange={handleChange}
//           min="1"
//         />

//         <input
//           type="text"
//           name="orderStatus"
//           placeholder="Order Status"
//           value={formData.orderStatus}
//           onChange={handleChange}
//         />

//         <button type="submit">Submit Order</button>
//       </form>
//     </div>
//   );
// }

// export default AddOrder;
import React, { useState } from "react";
import api from "../utils/api";

const initialState = {
  restaurantName: "",
  cuisineType: "",
  menuItemName: "",
  menuItemDescription: "",
  menuItemPrice: "",
  quantity: "",
  orderStatus: "",
};

function AddOrder({ onOrderAdded }) {
  const [form, setForm] = useState(initialState);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const isFormValid = () =>
    Object.values(form).every((value) => value.trim() !== "");

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!isFormValid()) {
      return;
    }

    const payload = {
      ...form,
      menuItemPrice: parseFloat(form.menuItemPrice),
      quantity: parseInt(form.quantity, 10),
    };

    try {
      await api.post("/orders", payload);
      setForm(initialState);
      if (onOrderAdded) {
        onOrderAdded();
      }
    } catch (err) {
      console.error("Failed to add order:", err);
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        name="restaurantName"
        placeholder="Restaurant Name"
        value={form.restaurantName}
        onChange={handleChange}
      />
      <input
        type="text"
        name="cuisineType"
        placeholder="Cuisine Type"
        value={form.cuisineType}
        onChange={handleChange}
      />
      <input
        type="text"
        name="menuItemName"
        placeholder="Menu Item Name"
        value={form.menuItemName}
        onChange={handleChange}
      />
      <input
        type="text"
        name="menuItemDescription"
        placeholder="Item Description"
        value={form.menuItemDescription}
        onChange={handleChange}
      />
      <input
        type="number"
        name="menuItemPrice"
        placeholder="Price"
        value={form.menuItemPrice}
        onChange={handleChange}
      />
      <input
        type="number"
        name="quantity"
        placeholder="Quantity"
        value={form.quantity}
        onChange={handleChange}
      />
      <input
        type="text"
        name="orderStatus"
        placeholder="Order Status"
        value={form.orderStatus}
        onChange={handleChange}
      />
      <button type="submit">Submit Order</button>
    </form>
  );
}

export default AddOrder;