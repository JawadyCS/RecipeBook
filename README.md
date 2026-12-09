# Digital Recipe Book

A Java text-menu program that stores recipes and lets you search, rate and scale them.

**Authors:** Jawad Alkhawam, Ishan Sayed

## Features

- Recipes with ingredients, steps and tags
- Three recipe types: General, Dessert, Drink
- Search by title, ingredient or tag
- Rate recipes and list the top-rated ones
- Scale a recipe to a new number of servings
- Add your own recipes
- 5 sample recipes loaded at startup

## How to run 

1. Open the project in BlueJ.
2. Click **Compile**.
3. Right-click the `Main` class and choose `void main(String[] args)`.
4. Use the menu in the terminal window.

### Run from the Windows terminal


1. Open the project folder in File Explorer.
2. Click the address bar, type `cmd`, and press Enter. A terminal opens in that folder.
3. Compile the Main file:

    javac Main.java

4. Run the program: 

    java Main

## How to use

Type a number from the menu and press Enter.

| Option | What it does |
|---|---|
| 1 | Show how many recipes there are of each type |
| 2 | List all recipes |
| 3 | List recipes by type (General, Dessert, Drink) |
| 4 | Search by title, ingredient or tag |
| 5 | Show the full details of one recipe (type its exact title) |
| 6 | Rate a recipe from 0 to 5 |
| 7 | List top-rated recipes, highest first |
| 8 | Scale a recipe to a new number of servings |
| 9 | Add your own recipe |
| 0 | Exit |

## Classes

- `Main`: text menu and sample data
- `RecipeBook`: stores and searches recipes
- `Recipe`, `DessertRecipe`, `DrinkRecipe`: recipe types
- `Ingredient`: name, quantity and unit
- `Tag`, `Unit`: enums
- Test classes: JUnit tests

## License

GNU General Public License v3.0, see the `LICENSE` file.