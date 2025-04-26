package com.example.foodiesapi.controller;


import com.example.foodiesapi.io.FoodRequest;
import com.example.foodiesapi.io.FoodResponse;
import com.example.foodiesapi.service.FoodService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@AllArgsConstructor
@CrossOrigin("*")
public class FoodController {

    private final FoodService foodService;

    //this is a handler method which will accept food details and file once we accept it we convert the
    // string into object and pass it to food service the request object and file and it will generate
    // public url and we add it into food entity object and store it into mongodb collection and the response object contains the id

    @PostMapping
    public FoodResponse addFood(@RequestPart("food") String foodString,
                                @RequestPart("file")MultipartFile file){

        ObjectMapper objectMapper= new ObjectMapper();
        FoodRequest request =  null;
        try{
           request = objectMapper.readValue(foodString, FoodRequest.class);
        }
        catch (JsonProcessingException ex){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid JSON format");
        }
        FoodResponse response = foodService.addFood(request,file);
        return response;
    }

    @GetMapping
    public List<FoodResponse> readFoods(){
        return foodService.readFoods();

    }

    @GetMapping("/{id}")
    public FoodResponse readFood(@PathVariable String id){
       return foodService.readFood(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFood(@PathVariable String id){
        foodService.deleteFood(id);
    }

}
