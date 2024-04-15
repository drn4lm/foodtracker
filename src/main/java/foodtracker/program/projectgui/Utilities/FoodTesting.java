/**
package foodtracker.program.projectgui.Utilities;

import foodtracker.program.projectgui.Objects.*;
import foodtracker.program.projectgui.Program.Data;
import java.util.ArrayList;

 import static org.junit.jupiter.api.Assertions.*;

public class FoodTesting extends Data {
    @Test
    public void toStringRecipeOneRecipe() { //test toString for recipe for one string
        String expected = "pizza: \n" +
                "4 ounces of dough\n" +
                "2 ounces of sauce\n";
        Ingredient temp = new Ingredient("dough", 4, FoodType.SOLID);
        Ingredient temp2 = new Ingredient("sauce", 2, FoodType.LIQUID);
        ArrayList<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(temp);
        ingredients.add(temp2);
        Recipe recipe = new Recipe("pizza", ingredients);
        assertEquals(expected, recipe.toString());
    }

    @Test
    public void toStringRecipeTwoRecipe() { //test toString for multiple recipes
        String expected = "pizza: \n" +
                "2 ounces of dough\n" +
                "2 ounces of sauce\n";

        String expected2 = "burger: \n" +
                "1 ounces of bun\n" +
                "2 ounces of patty\n";
        Ingredient temp = new Ingredient("dough", 2, FoodType.SOLID);
        Ingredient temp2 = new Ingredient("sauce", 2, FoodType.LIQUID);
        ArrayList<Ingredient> ingredients1 = new ArrayList<>();
        ingredients1.add(temp);
        ingredients1.add(temp2);
        Ingredient temp3 = new Ingredient("bun", 1, FoodType.SOLID);
        Ingredient temp4 = new Ingredient("patty", 2, FoodType.SOLID);
        ArrayList<Ingredient> ingredients2 = new ArrayList<>();
        ingredients2.add(temp3);
        ingredients2.add(temp4);
        ArrayList<Recipe> testRecipes = new ArrayList<>();
        testRecipes.add(new Recipe("pizza", ingredients1));
        testRecipes.add(new Recipe("burger", ingredients2));

        assertEquals(expected, testRecipes.get(0).toString());
        assertEquals(expected2, testRecipes.get(1).toString());
    }

    @Test
    public void ingredientToString() { //test toString for an ingredient
        Ingredient ingredient = new Ingredient("salt", 1, FoodType.SOLID);
        String expected = "1 ounces of salt";
        assertEquals(expected, ingredient.toString());
    }

    @Test
    public void posNumTest() {
        Assertions.assertTrue(Data.posNum(5));
        Assertions.assertTrue(Data.posNum(102274));
        Assertions.assertFalse(Data.posNum(-18));
        Assertions.assertFalse(Data.posNum(-1822));
    }



    @Test
    public void getTotal() {
        FoodItem banana = new FoodItem("Banana", 12);
        FoodItem apple = new FoodItem("Apple", 30);
        FoodItem steak = new FoodItem("Steak", 400);
        ArrayList<FoodItem> list = new ArrayList<>();
        list.add(banana);
        list.add(apple);
        list.add(steak);
        Assertions.assertEquals(442, Data.getTotal(list));
    }
    @Test
    public void getAverage() {
        FoodItem banana = new FoodItem("Banana", 60);
        FoodItem apple = new FoodItem("Apple", 30);
        FoodItem steak = new FoodItem("Steak", 300);
        ArrayList<FoodItem> list = new ArrayList<>();
        list.add(banana);
        list.add(apple);
        list.add(steak);
        Assertions.assertEquals(130, Data.getTotal(list)/list.size());
    }

    @Test
    public void minIngredient() {
        Ingredient pasta = new Ingredient("pasta", 50, FoodType.SOLID);
        Ingredient sauce = new Ingredient("sauce", 100, FoodType.LIQUID);
        Ingredient cheese = new Ingredient("cheese", 75, FoodType.SOLID);
        ArrayList<Ingredient> ingr = new ArrayList<>();
        ingr.add(pasta);
        ingr.add(sauce);
        ingr.add(cheese);
        Recipe lasagna = new Recipe("Lasagna", ingr);

        Ingredient water = new Ingredient("pasta", 1, FoodType.LIQUID);
        ArrayList<Ingredient> ingr2 = new ArrayList<>();
        ingr.add(water);
        Recipe ice = new Recipe("Lasagna", ingr2);

        Data.recipes.add(lasagna);
        Data.recipes.add(ice);
        ArrayList<Recipe> rec = new ArrayList<>();
        rec.add(lasagna);

        Assertions.assertEquals(rec, Data.choiceTen(2));
    }

    @Test
    public void choiceThreeRemoveItem() { //removing a valid fooditem
        Data.foodItems.clear();
        FoodItem newItem = new FoodItem("pizza", 1000);
        FoodItem newItem2 = new FoodItem("burger", 1000);
        Data.foodItems.add(newItem);
        Data.foodItems.add(newItem2);
        Data.choiceThree("pizza");
        ArrayList<FoodItem> expected = new ArrayList<>();
        expected.add(newItem2);
        Assertions.assertEquals(expected, Data.foodItems);
    }

    @Test
    public void choiceThreeRemoveInvalidFoodItem() { //removing invalid item
        Data.foodItems.clear();
        FoodItem newItem = new FoodItem("pizza", 1000);
        FoodItem newItem2 = new FoodItem("burger", 1000);
        Data.foodItems.add(newItem);
        Data.foodItems.add(newItem2);
        Data.choiceThree("sushi");
        ArrayList<FoodItem> expected = new ArrayList<>();
        expected.add(newItem);
        expected.add(newItem2);
        Assertions.assertEquals(expected, Data.foodItems);
    }

    @Test
    public void equalsTrue() {
        FoodItem newItem = new FoodItem("pizza", 1000);
        FoodItem newItem2 = new FoodItem("pizza", 1000);
        assertTrue(newItem.equals(newItem2));
    }
}
 */