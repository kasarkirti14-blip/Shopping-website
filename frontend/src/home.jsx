// src/components/Home.jsx
import React, { useContext } from "react";
import { AppContext } from "../Context/Context";// ✅ AppContext import करा

const Home = () => {
  // Line 7: AppContext वापरा
  const { data } = useContext(AppContext); // ✅ 

  return (
    <div>
      {data && data.map((product) => (
        <div key={product.id}>{product.name}</div>
      ))}
    </div>
  );
};

export default Home;