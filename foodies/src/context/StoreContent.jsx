import { createContext, useEffect, useState } from "react";
import { fetchFoodList } from "../service/foodService";
fetchFoodList
export const StoreContext = createContext(null);

export const StoreContextProvider = (props) => {
  const [foodList, setFoodList] = useState([]);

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

  const contextValue = {
    foodList
  };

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