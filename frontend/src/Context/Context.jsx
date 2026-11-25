
import React, { createContext, useState, useEffect } from "react";
import axios from "../axios";

export const AppContext = createContext(null);

export const AppProvider = ({ children }) => {
  const [data, setData] = useState([]);
  const [cart, setCart] = useState([]);
  const [isError, setIsError] = useState(false);

  const fetchProducts = async () => {
    try {
      setIsError(false);

      console.log("Fetching products...");
      const response = await axios.get("/products");

      console.log("Product response:", response.data);
      setData(Array.isArray(response.data) ? response.data : []);
    } catch (error) {
      console.error("Error fetching products:", error);
      console.error("Status:", error.response?.status);
      console.error("Response:", error.response?.data);

      setIsError(true);
      setData([]);
    }
  };

  const addToCart = (product) => {
    setCart((previousCart) => {
      const existingItem = previousCart.find(
        (item) => String(item.id) === String(product.id)
      );

      if (existingItem) {
        return previousCart.map((item) =>
          String(item.id) === String(product.id)
            ? {
                ...item,
                quantity: Math.min(
                  (item.quantity || 1) + 1,
                  item.stockQuantity
                ),
              }
            : item
        );
      }

      return [...previousCart, { ...product, quantity: 1 }];
    });
  };

  const removeFromCart = (productId) => {
    setCart((previousCart) =>
      previousCart.filter(
        (item) => String(item.id) !== String(productId)
      )
    );
  };

  const clearCart = () => {
    setCart([]);
  };

  useEffect(() => {
    fetchProducts();
  }, []);

  return (
    <AppContext.Provider
      value={{
        data,
        setData,
        cart,
        setCart,
        isError,
        addToCart,
        removeFromCart,
        clearCart,
        fetchProducts,
        refreshData: fetchProducts,
      }}
    >
      {children}
    </AppContext.Provider>
  );
};

export default AppProvider;
