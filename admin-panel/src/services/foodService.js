import axios from "axios";

const API_URL = 'http://localhost:8080/api/foods';

export const addFood = async (foodData, image) => {
    const formData = new FormData();
    formData.append('food',JSON.stringify(foodData));
    formData.append('file',image);

    try {
        await axios.post(API_URL,formData,{headers:{"Content-Type":"multipart/form-data"}});
        /*
        if(response.status === 200){
          alert('Food Added Successfully.');
          setData({name:'', description:'',category:'Biryani',price:''});
          setImage(null);
        }
        */
      } catch (error) {
        console.log('Error',error);
        //alert('Error adding food');
        throw error;
      }
}


//listfood kosam idhi

export const getFoodList = async () => {
  
  try {
    const response = await axios.get(API_URL);
    console.log(response.data);
    return response.data;

    /*
    if (response.status === 200) {
      setList(response.data);
    } else {
      toast.error('Error while reading the foods.');
    }
    */
  } catch (error) {
    console.error('Error Fetching food list',error);
    toast.error('Something went wrong.');
  }
}

export const deleteFood = async (foodId) =>{

  try {

    const response= await axios.delete(API_URL+"/"+foodId);
    return response.status===204;
      
  } catch (error) {
    console.log('Error while deleteing the food.',error);
    throw error;
    
  }
      
  /*
      await fetchList();
      if(response.status == 204){
        toast.success('Food Removed.');
      }
      else{
        toast.error('Error occured while removing the food');
      }
        */
}