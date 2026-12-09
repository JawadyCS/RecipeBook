

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * The test class RecipeBookTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RecipeBookTest
{
    /**
     * Default constructor for test class RecipeBookTest
     */
    public RecipeBookTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void testSearchByIngredient()
    {
        RecipeBook recipeBo1 = new RecipeBook();
        DessertRecipe dessertR1 = new DessertRecipe("apple pie", 6, 5);
        dessertR1.addIngredient(new Ingredient("apple", 10, Unit.PIECE));
        dessertR1.addIngredient(new Ingredient("sugar", 1, Unit.CUP));
        dessertR1.addIngredient(new Ingredient("flour", 200, Unit.GRAM));
        recipeBo1.addRecipe(dessertR1);
    
        ArrayList<Recipe> results = recipeBo1.searchByIngredient("sugar");
    
        assertEquals(1, results.size());
        assertTrue(results.contains(dessertR1));
        assertEquals(0, recipeBo1.searchByIngredient("salt").size());
    }
    

    @Test
    public void testGetTopRated()
    {
        RecipeBook recipeBo1 = new RecipeBook();
        Recipe recipe1 = new Recipe("burrito", 2);
        Recipe recipe2 = new Recipe("pizza", 5);
        DrinkRecipe drinkRec1 = new DrinkRecipe("milkshake", 1, "chocolate", false);
        DessertRecipe dessertR1 = new DessertRecipe("cheesecake", 1, 5);
        recipeBo1.addRecipe(recipe1);
        recipeBo1.addRecipe(recipe2);
        recipeBo1.addRecipe(drinkRec1);
        recipeBo1.addRecipe(dessertR1);
        recipe1.rate(5);
        recipe2.rate(4.3);
        drinkRec1.rate(3.8);
        dessertR1.rate(2.9);

        ArrayList<Recipe> results = recipeBo1.getTopRated();

        assertEquals(2, results.size());
        assertEquals(true, results.contains(recipe1));
        assertEquals(true, results.contains(recipe2));
        assertEquals(false, results.contains(drinkRec1));
        assertEquals(false, results.contains(dessertR1));
    }
}

