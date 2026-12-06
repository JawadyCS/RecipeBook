
/**
 * Write a description of class DesertRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DessertRecipe extends Recipe
{
    int sweetness;
    
    public DessertRecipe(String title, int servings, int sweetness)
    {
        super(title, servings);
        this.sweetness = sweetness;    
    }
    
    public int getSweetness() {
        return sweetness;
    }
    
    public void setSweetness(int sweetness) {
        this.sweetness = sweetness;
    }
}