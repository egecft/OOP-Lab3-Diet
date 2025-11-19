package diet;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a complete menu.
 * 
 * It can be made up of both packaged products and servings of given recipes.
 *
 */
public class Menu implements NutritionalElement {
	private String name;
	private Food food; // reference to Food to access raw materials

	private Map<String, Double> recipeAmounts = new HashMap<>();  // recipe name  -> number of grams
	private Map<String, Integer> productAmounts = new HashMap<>();  // product name  -> number of units
	// two different maps since recipes are in grams and products are in units

	public Menu(String name, Food food) {
		this.name = name;
		this.food = food;
	}

	/**
	 * Adds a given serving size of a recipe.
	 * The recipe is a name of a recipe defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param recipe the name of the recipe to be used as ingredient
	 * @param quantity the amount in grams of the recipe to be used
	 * @return the same Menu to allow method chaining
	 */
    public Menu addRecipe(String recipe, double quantity) {
		recipeAmounts.put(recipe, quantity);
		return this;
	}

	/**
	 * Adds a unit of a packaged product.
	 * The product is a name of a product defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param product the name of the product to be used as ingredient
	 * @return the same Menu to allow method chaining
	 */
    public Menu addProduct(String product) {
		productAmounts.put(product, productAmounts.getOrDefault(product, 0)+1);
		return this;
	}

	@Override
	public String getName() {
		return name;
	}

	/**
	 * Total KCal in the menu
	 */
	@Override
	public double getCalories() {
		double totalCalories = 0.0;

		for (Map.Entry<String, Double> entry: recipeAmounts.entrySet()) {
			totalCalories += food.getRecipe(entry.getKey()).getCalories() * entry.getValue() / 100.0;
		}

		for (Map.Entry<String, Integer> entry: productAmounts.entrySet()) {
			totalCalories += food.getProduct(entry.getKey()).getCalories() * entry.getValue();
		}

		return totalCalories;
	}

	/**
	 * Total proteins in the menu
	 */
	@Override
	public double getProteins() {
		double totalProteins = 0.0;

		for (Map.Entry<String, Double> entry: recipeAmounts.entrySet()) {
			totalProteins += food.getRecipe(entry.getKey()).getProteins() * entry.getValue() / 100.0;
		}

		for (Map.Entry<String, Integer> entry: productAmounts.entrySet()) {
			totalProteins += food.getProduct(entry.getKey()).getProteins() * entry.getValue();
		}

		return totalProteins;
	}

	/**
	 * Total carbs in the menu
	 */
	@Override
	public double getCarbs() {
		double totalCarbs = 0.0;

		for (Map.Entry<String, Double> entry: recipeAmounts.entrySet()) {
			totalCarbs += food.getRecipe(entry.getKey()).getCarbs() * entry.getValue() / 100.0;
		}

		for (Map.Entry<String, Integer> entry: productAmounts.entrySet()) {
			totalCarbs += food.getProduct(entry.getKey()).getCarbs() * entry.getValue();
		}

		return totalCarbs;
	}

	/**
	 * Total fats in the menu
	 */
	@Override
	public double getFat() {
		double totalFats = 0.0;

		for (Map.Entry<String, Double> entry: recipeAmounts.entrySet()) {
			totalFats += food.getRecipe(entry.getKey()).getFat() * entry.getValue() / 100.0;
		}

		for (Map.Entry<String, Integer> entry: productAmounts.entrySet()) {
			totalFats += food.getProduct(entry.getKey()).getFat() * entry.getValue();
		}

		return totalFats;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Menu} class it must always return {@code false}:
	 * nutritional values are provided for the whole menu.
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}
}