
/**
 * Write a description of class DessertRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DessertRecipe extends Recipe
{
    private int sweetness;
    
    /**
     * Create a dessert recipe.
     * sweetness must be 1-5. If an invalid value is entered, sweetness defaults to 1.
     */
    public DessertRecipe(String title, int servings, int sweetness)
    {
        super(title, servings);
        this.sweetness = 1;
        setSweetness(sweetness);   
    }
    
    public int getSweetness() {
        return sweetness;
    }
    
    public boolean setSweetness(int sweetness) {
        if (sweetness >= 1 && sweetness <= 5) {
            this.sweetness = sweetness;
            return true;
        }
        
        return false;
    }
    
    public String getType() {
        return "Dessert";
    }
    
    public String getSpecialInfo() {
        return " - Sweetness (1-5): " + sweetness;
    }
}