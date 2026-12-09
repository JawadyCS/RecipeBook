

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class RecipeTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RecipeTest
{
    /**
     * Default constructor for test class RecipeTest
     */
    public RecipeTest()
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
    public void testAverageRating()
    {
        DrinkRecipe drinkRec1 = new DrinkRecipe("Milkshake", 1, "strawberry", false);
        assertEquals(true, drinkRec1.rate(4.0));
        assertEquals(true, drinkRec1.rate(5.0));
        assertEquals(false, drinkRec1.rate(6.0));
        assertEquals(4.5, drinkRec1.getAverageRating(), 0.1);
    }

    @Test
    public void testScaleServings()
    {
        Recipe recipe1 = new Recipe("Scrambled Eggs", 2);
        assertEquals(2, recipe1.getServings());
        Ingredient ingredie1 = new Ingredient("Eggs", 3, Unit.PIECE);
        assertEquals(true, recipe1.addIngredient(ingredie1));
        Ingredient ingredie2 = new Ingredient("Salt", 1, Unit.TSP);
        assertEquals(true, recipe1.addIngredient(ingredie2));
        assertEquals(true, recipe1.scaleServings(3));
        assertEquals(4.5, ingredie1.getQuantity(), 0.1);
        assertEquals(1.5, ingredie2.getQuantity(), 0.1);
    }
}