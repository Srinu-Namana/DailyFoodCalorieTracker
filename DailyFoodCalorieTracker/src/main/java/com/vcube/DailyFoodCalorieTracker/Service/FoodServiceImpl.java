package com.vcube.DailyFoodCalorieTracker.Service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vcube.DailyFoodCalorieTracker.Model.FoodTrackerModel;
import com.vcube.DailyFoodCalorieTracker.Repo.FoodRepository;

@Service
public class FoodServiceImpl implements FoodService {

	@Autowired
	FoodRepository foodRepo;

	@Override
	public FoodTrackerModel createFoodEntry(FoodTrackerModel food) {
		return foodRepo.save(food);
	}

	@Override
	public List<FoodTrackerModel> getAllFoodEntries() {
		return foodRepo.findAll();
	}

	@Override
	public FoodTrackerModel getFoodEntryById(Integer id) {
		return foodRepo.findById(id).orElse(null);
	}

	@Override
	public FoodTrackerModel updateFoodEntry(FoodTrackerModel food, Integer id) {

		FoodTrackerModel existingFood = foodRepo.findById(id).orElse(null);

		if (existingFood != null) {

			existingFood.setFoodName(food.getFoodName());
			existingFood.setMealType(food.getMealType());
			existingFood.setQuantity(food.getQuantity());
			existingFood.setCalories(food.getCalories());
			existingFood.setProtein(food.getProtein());
			existingFood.setCarbohydrates(food.getCarbohydrates());
			existingFood.setFat(food.getFat());
			existingFood.setFoodDate(food.getFoodDate());

			return foodRepo.save(existingFood);
		}

		return null;
	}

	@Override
	public void deleteFoodEntry(Integer id) {
		foodRepo.deleteById(id);
	}

	@Override
	public List<FoodTrackerModel> findByFoodDate(LocalDate foodDate) {
		return foodRepo.findAllByFoodDate(foodDate);
	}

	@Override
	public List<FoodTrackerModel> findByMealType(String mealType) {
		return foodRepo.findAllByMealType(mealType);
	}
}