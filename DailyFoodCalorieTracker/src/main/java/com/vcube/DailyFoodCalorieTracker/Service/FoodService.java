package com.vcube.DailyFoodCalorieTracker.Service;

import java.time.LocalDate;
import java.util.List;

import com.vcube.DailyFoodCalorieTracker.Model.FoodTrackerModel;

public interface FoodService {

	FoodTrackerModel createFoodEntry(FoodTrackerModel food);

	List<FoodTrackerModel> getAllFoodEntries();

	FoodTrackerModel getFoodEntryById(Integer id);

	FoodTrackerModel updateFoodEntry(FoodTrackerModel food, Integer id);

	void deleteFoodEntry(Integer id);

	List<FoodTrackerModel> findByFoodDate(LocalDate foodDate);

	List<FoodTrackerModel> findByMealType(String mealType);
}
