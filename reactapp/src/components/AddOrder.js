import React, { useState } from "react";
import api from "../utils/api";

const initialForm = {
  restaurantName: "",
  cuisineType: "",
  menuItemName: "",
  menuItemDescription: "",
  menuItemPrice: "",
  quantity: "",
  orderStatus: "",
};

function AddOrder({ onOrderAdded }) {
  const [formData, setFormData] = useState(initialForm);

  const handleChange = (event) => {
    const { name, value } = event.target;
    setFormData((previous) => ({
      ...previous,
      [name]: value,
    }));
  };

  const handleSubmit = async (event) => {
    event.preventDefault();

    if (Object.values(formData).some((value) => String(value).trim() === "")) {
      return;
    }

    const payload = {
      ...formData,
      menuItemPrice: parseFloat(formData.menuItemPrice),
      quantity: parseInt(formData.quantity, 10),
    };

    await api.post("/orders", payload);
    setFormData(initialForm);

    if (onOrderAdded) {
      onOrderAdded();
    }
  };

  return (
    <section>
      <h2>Add New Order</h2>
      <form onSubmit={handleSubmit}>
        <input
          name="restaurantName"
          placeholder="Restaurant Name"
          value={formData.restaurantName}
          onChange={handleChange}
        />
        <input
          name="cuisineType"
          placeholder="Cuisine Type"
          value={formData.cuisineType}
          onChange={handleChange}
        />
        <input
          name="menuItemName"
          placeholder="Menu Item Name"
          value={formData.menuItemName}
          onChange={handleChange}
        />
        <input
          name="menuItemDescription"
          placeholder="Item Description"
          value={formData.menuItemDescription}
          onChange={handleChange}
        />
        <input
          type="number"
          name="menuItemPrice"
          placeholder="Price"
          value={formData.menuItemPrice}
          onChange={handleChange}
        />
        <input
          type="number"
          name="quantity"
          placeholder="Quantity"
          value={formData.quantity}
          onChange={handleChange}
        />
        <input
          name="orderStatus"
          placeholder="Order Status"
          value={formData.orderStatus}
          onChange={handleChange}
        />
        <button type="submit">Submit Order</button>
      </form>
    </section>
  );
}

export default AddOrder;
