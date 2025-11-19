package diet;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a recipe of the diet.
 * 
 * A recipe consists of a a set of ingredients that are given amounts of raw materials.
 * The overall nutritional values of a recipe can be computed
 * on the basis of the ingredients' values and are expressed per 100g
 * 
 *
 */
public class Recipe implements NutritionalElement {
	private String name;
	private Food food; // reference to Food to access raw materials

	private Map<String, Double> ingredients = new HashMap<>();
	// material name -> grams

	public Recipe(String name, Food food) {
		this.name = name;
		this.food = food;
	}
	
	/**
	 * Adds the given quantity of an ingredient to the recipe.
	 * The ingredient is a raw material.
	 * 
	 * @param material the name of the raw material to be used as ingredient
	 * @param quantity the amount in grams of the raw material to be used
	 * @return the same Recipe object, it allows method chaining.
	 */
	public Recipe addIngredient(String material, double quantity) {
		ingredients.put(material, quantity);
		return this; // allowing method chaning for addition of next ingredients
	}

	@Override
	public String getName() {
		return name;
	}

	
	@Override
	public double getCalories() {
		double totalGrams = 0.0;
		for (double g: ingredients.values()) {
			totalGrams += g;
		}

		double totalCalories = 0.0;
		for (Map.Entry<String, Double> entry: ingredients.entrySet()) { // for each (materialName, grams) entry
			NutritionalElement rawMaterial = food.getRawMaterial(entry.getKey());
			double grams = entry.getValue();
			totalCalories += rawMaterial.getCalories() * grams / 100.0;
		}
		return totalCalories * 100.0 / totalGrams;
	}
	

	@Override
	public double getProteins() {
		double totalGrams = 0.0;
		for (double g: ingredients.values()) {
			totalGrams += g;
		}

		double totalProteins = 0.0;
		for (Map.Entry<String, Double> entry: ingredients.entrySet()) { // for each (materialName, grams) entry
			NutritionalElement rawMaterial = food.getRawMaterial(entry.getKey());
			double grams = entry.getValue();
			totalProteins += rawMaterial.getProteins() * grams / 100.0;
		}
		return totalProteins * 100.0 / totalGrams;
	}

	@Override
	public double getCarbs() {
		double totalGrams = 0.0;
		for (double g: ingredients.values()) {
			totalGrams += g;
		}

		double totalCarbs = 0.0;
		for (Map.Entry<String, Double> entry: ingredients.entrySet()) { // for each (materialName, grams) entry
			NutritionalElement rawMaterial = food.getRawMaterial(entry.getKey());
			double grams = entry.getValue();
			totalCarbs += rawMaterial.getCarbs() * grams / 100.0;
		}
		return totalCarbs * 100.0 / totalGrams;
	}

	@Override
	public double getFat() {
		double totalGrams = 0.0;
		for (double g: ingredients.values()) {
			totalGrams += g;
		}

		double totalFats = 0.0;
		for (Map.Entry<String, Double> entry: ingredients.entrySet()) { // for each (materialName, grams) entry
			NutritionalElement rawMaterial = food.getRawMaterial(entry.getKey());
			double grams = entry.getValue();
			totalFats += rawMaterial.getFat() * grams / 100.0;
		}
		return totalFats * 100.0 / totalGrams;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Recipe} class it must always return {@code true}:
	 * a recipe expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}
	
}
