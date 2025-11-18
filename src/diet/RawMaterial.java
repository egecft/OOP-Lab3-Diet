package diet;

public class RawMaterial implements NutritionalElement{
    private String name;
    private double calories;
    private double proteins;
    private double carbs;
    private double fats;

    public RawMaterial(String name, double calories, double proteins, double carbs, double fats) {
        this.name = name;
        this.calories = calories;
        this.proteins = proteins;
        this.carbs = carbs;
        this.fats = fats;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getCalories() {
        return calories;
    }
    
    @Override
    public double getProteins() {
        return proteins;
    }

    @Override
    public double getCarbs() {
        return carbs;
    }

    @Override
    public double getFat() {
        return fats;
    }

    @Override
    public boolean per100g() {
        return true;
    }
}
