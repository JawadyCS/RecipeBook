
/**
 * Write a description of class DrinkRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DrinkRecipe extends Recipe
{
    String flavour; 
 
    public DrinkRecipe(String title, int servings, String flavour)
    {
        super(title, servings);
        this.flavour = flavour;
    }
}  
    public String getflavour()
    {
        return flavour;
    }
    public void setflavour(String flavour){
        this.flavour = flavour;
    }

