package com.vcube.DailyFoodCalorieTracker.Repo;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.vcube.DailyFoodCalorieTracker.Model.FoodTrackerModel;

public interface FoodRepository extends JpaRepository<FoodTrackerModel, Integer> {

	List<FoodTrackerModel> findAllByFoodDate(LocalDate foodDate);

	List<FoodTrackerModel> findAllByMealType(String mealType);
}