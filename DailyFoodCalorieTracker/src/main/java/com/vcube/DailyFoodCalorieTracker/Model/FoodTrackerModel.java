package com.vcube.DailyFoodCalorieTracker.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "food_entry")
@Getter
@Setter
public class FoodTrackerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String foodName;
    private String mealType;

    private Double quantity;
    private Double calories;
    private Double protein;
    private Double carbohydrates;
    private Double fat;

    private LocalDate foodDate;
}