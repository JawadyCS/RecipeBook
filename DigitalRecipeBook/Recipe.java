import java.util.ArrayList;
import java.util.HashSet;

/**
 * Write a description of class Recipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Recipe
{
    String title;
    int servings;
    ArrayList<Ingredient> ingredients;
    ArrayList<String> steps;
    ArrayList<Double> ratings;
    HashSet<Tag> tags;
    
    public Recipe(String title,int servings)
    {
        this.title = title;
        this.servings = servings;
        ingredients = new ArrayList<>();
        steps = new ArrayList<>();
        ratings = new ArrayList<>();
        tags = new HashSet<>();
    }
    
    public String getTitle() {
        return title;
    }
    
    public int getServings() {
        return servings;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public boolean setServings(int servings) {
        if (servings > 0) {
            this.servings = servings;
            return true;
        }
        return false;
    }
    
    public boolean addIngredient(Ingredient ingredient) {
        // complete Ingredient equals()
        if (ingredients.contains(ingredient)) {
            return false;
        }
        
        ingredients.add(ingredient);
        return true;
    }
    
    public boolean hasIngredient(String name) {
        return false;
    }
    
    public void addStep(String step) {
        
    }
    
    public void addTag(Tag tag) {
        
    }
    
    public boolean hasTag(Tag tag) {
        return false;
    }
    
    /**
     * Rate a recipe (0.0 - 5.0)
     * 
     * Returns true if the rating is valid,
     * returns false otherwise.
     */
    public boolean rate(double rating) {
        if (rating >= 0 && rating <= 5) {
            ratings.add(rating);
            return true;
        }
        return false;
    }
    
    public double getAverageRating() {
        if (ratings.size() == 0) {
            return 0;
        }
        
        double sum = 0;
        for (double rating : ratings) {
            sum += rating;
        }
        
        return (sum / ratings.size());
    }

    /**
     * Scales the recipe's servings by the given number. 
     * 
     * Returns true if newServings is greater than 0,
     * returns false otherwise.
     */
    public boolean scaleServings(int newServings) {
        if (newServings > 0) {
            
            double factor = newServings / (double) servings;
            for (Ingredient ingredient : ingredients) {
                ingredient.scale(factor);
            }
            
            servings = newServings;
            return true;
        }
        return false;
    }
    
    public String toString() {
        return title;
    }
}