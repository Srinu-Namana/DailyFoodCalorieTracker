package com.vcube.DailyFoodCalorieTracker.Contoller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.DailyFoodCalorieTracker.Model.FoodTrackerModel;
import com.vcube.DailyFoodCalorieTracker.Service.FoodService;

@RestController
@RequestMapping("/food")
public class FoodController {

    @Autowired
    FoodService service;

    // Create food entry
    // http://localhost:7788/food/create
    @PostMapping("/create")
    public FoodTrackerModel createFoodEntry(@RequestBody FoodTrackerModel food) {
        return service.createFoodEntry(food);
    }

    // Get all food entries
   // http://localhost:7788/food/all
    @GetMapping("/all")
    public List<FoodTrackerModel> getAllFoodEntries() {
        return service.getAllFoodEntries();
    }

    // Get food entry by ID
    // http://localhost:7788/food/get/2
    @GetMapping("/get/{id}")
    public FoodTrackerModel getFoodEntryById(@PathVariable Integer id) {
        return service.getFoodEntryById(id);
    }

    // Update food entry
   //  http://localhost:7788/food/update/4
    @PutMapping("/update/{id}")
    public FoodTrackerModel updateFoodEntry(
            @RequestBody FoodTrackerModel food,
            @PathVariable Integer id) {
        return service.updateFoodEntry(food, id);
    }

    // Delete food entry
    // http://localhost:7788/food/delete/5
    @DeleteMapping("/delete/{id}")
    public String deleteFoodEntry(@PathVariable Integer id) {
        service.deleteFoodEntry(id);
        return "Food entry deleted successfully";
    }

    // Search by date
    //  http://localhost:7788/food/date/2026-11-06
    @GetMapping("/date/{foodDate}")
    public List<FoodTrackerModel> findByFoodDate(
            @PathVariable LocalDate foodDate) {
        return service.findByFoodDate(foodDate);
    }

    // Search by meal type
    //  http://localhost:7788/food/meal/Dinner
    @GetMapping("/meal/{mealType}")
    public List<FoodTrackerModel> findByMealType(
            @PathVariable String mealType) {
        return service.findByMealType(mealType);
    }
}