import java.util.ArrayList;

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
    ArrayList<Tag> tags;
    
    public Recipe(String title,int servings)
    {
        this.title = title;
        this.servings = servings;
    }
}