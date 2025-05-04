import { createContext, useEffect, useState } from "react";
import { fetchFoodList } from "../service/foodService";

export const StoreContext = createContext(null);

export const StoreContextProvider = (props) => {
  const [foodList, setFoodList] = useState([]);
  const [quantities,setQuantities] = useState([])


  const increaseQty = (foodId) => {
    setQuantities((prev) => ({...prev, [foodId]: (prev[foodId] || 0)+1}));
  }

  const decreaseQty = (foodId) => {
    setQuantities((prev) => ({...prev, [foodId]: prev[foodId] > 0 ? prev[foodId]-1 : 0}));    
  }
  const removeFromCart = (foodId) => {
    setQuantities((prevQuantities) => {
      const updatedQuantities = {...prevQuantities};
      delete updatedQuantities[foodId];
      return updatedQuantities;
    })
  }  

  const contextValue = {
    foodList,
    increaseQty,
    decreaseQty,
    quantities,
    removeFromCart
  };

  useEffect(() => {
    async function loadData() {
      try {
        const data = await fetchFoodList();
        console.log("Fetched food list:", data);
        setFoodList(data);
      } catch (error) {
        console.error("Failed to fetch food list:", error);
      }
    }
    loadData();
  }, []);

  return (
    <StoreContext.Provider value={contextValue}>
      {props.children}
    </StoreContext.Provider>
  );
};


//when the application is started useEffect is started
    //fetchFoodlist() => api call to backend service
    //once response is got we will set to foodList
    //foodList is passed to ContextValue
    //contextValue is passd to ContextProvider
    //and all our components can access the contextValue(FoodList)