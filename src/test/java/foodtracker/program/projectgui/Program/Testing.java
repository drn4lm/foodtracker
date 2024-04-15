package foodtracker.program.projectgui.Program;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.*;

import foodtracker.program.projectgui.Objects.FoodItem;
import foodtracker.program.projectgui.Objects.FoodType;
import foodtracker.program.projectgui.Objects.Ingredient;
import foodtracker.program.projectgui.Objects.Recipe;
import org.junit.jupiter.api.Test;

class Testing extends Data {

    @Test
    public void testTotal() {
        ArrayList<FoodItem> list = new ArrayList<>();
        FoodItem chips = new FoodItem("Chips", 170);
        FoodItem marshmallows = new FoodItem("Marshmallows", 40);
        FoodItem hotdog = new FoodItem("Hotdog", 200);
        list.add(chips);
        list.add(marshmallows);
        list.add(hotdog);
        assertEquals(410, Data.getTotal(list));
    }

    @Test
    public void testTotalWithZero() {
        ArrayList<FoodItem> list = new ArrayList<>();
        FoodItem chips = new FoodItem("Chips", 170);
        FoodItem marshmallows = new FoodItem("Marshmallows", 0);
        FoodItem hotdog = new FoodItem("Hotdog", 200);
        list.add(chips);
        list.add(marshmallows);
        list.add(hotdog);
        assertEquals(370, Data.getTotal(list));
    }

    @Test
    public void addFoodItem() {
        Data.foodItems.clear();
        ArrayList<FoodItem> actualFoods = new ArrayList<>();
        ArrayList<FoodItem> expectedFoods = new ArrayList<>();
        FoodItem newFood = new FoodItem("Chips", 170);
        expectedFoods.add(newFood);
        Data.choiceOne(newFood);
        assertEquals(expectedFoods, Data.foodItems);
    }
    @Test
    public void addInvalidFoodItem() {
        ArrayList<FoodItem> expected = new ArrayList<>();
        FoodItem newFood = new FoodItem("Sugar", -1);
        if (Data.posNum(newFood.getCalories())) {
            Data.getFoodItems().add(newFood);
        }
        assertEquals(expected, Data.getFoodItems());
    }

    @Test
    public void addInvalidRecipe() {
        ArrayList<Recipe> expected = new ArrayList<>();
        ArrayList<Ingredient> ingr = new ArrayList<>();
        Ingredient dough = new Ingredient("Dough", 15, FoodType.SOLID);
        if (Data.posNum(dough.getAmount())) {
            ingr.add(dough);
        }
        Ingredient chocolateChips = new Ingredient("Chocolate chips", -5, FoodType.SOLID);
        if (Data.posNum(chocolateChips.getAmount())) {
            ingr.add(chocolateChips);
        }
        Recipe newRecipe = new Recipe("Sugar", ingr);
        if (ingr.size() == 2) {
            Data.getRecipes().add(newRecipe);
        }
        assertEquals(expected, Data.getRecipes());
    }

    @Test
    public void printFoodList() {
        ArrayList<FoodItem> list = new ArrayList<>();
        FoodItem chocolate = new FoodItem("chocolate", 300);
        FoodItem salt = new FoodItem("salt", 0);
        FoodItem lettuce = new FoodItem("lettuce", 100);
        list.add(chocolate);
        list.add(salt);
        list.add(lettuce);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        System.setOut(printStream);
        for(FoodItem f: Data.getFoodItems()) {
            System.out.println(f.toString());
        }
        String output = outputStream.toString();
        String expected = "Food item: salt, Calories: 0\nFood item: lettuce, Calories: 100\nFood item: chocolate, Calories: 300\n";

        assertEquals(expected,output);
    }

    @Test
    public void printRecipeList() {
        ArrayList<Ingredient> temp1 = new ArrayList<>();
        ArrayList<Ingredient> temp2 = new ArrayList<>();

        Ingredient tomatoSauce = new Ingredient("Tomato Sauce", 5, FoodType.LIQUID);
        Ingredient meatBalls = new Ingredient("Meat balls", 10, FoodType.SOLID);
        Ingredient cheese = new Ingredient("Cheese", 2, FoodType.SOLID);
        temp1.add(tomatoSauce);
        temp1.add(meatBalls);
        temp1.add(cheese);

        Ingredient bread = new Ingredient("Bread", 8, FoodType.SOLID);
        Ingredient ham = new Ingredient("Ham", 5, FoodType.SOLID);
        Ingredient cheese2 = new Ingredient("Cheese", 5, FoodType.SOLID);
        temp2.add(bread);
        temp2.add(ham);
        temp2.add(cheese2);

        Recipe spaghetti = new Recipe("Spaghetti", temp1);
        Recipe sandwich = new Recipe("Sandwich", temp2);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        System.setOut(printStream);
        for(Recipe r: Data.getRecipes()) {
            System.out.println(r.toString());
        }
        String output = outputStream.toString();

        String expected = "Recipe name: Sandwich, Ingredients: {Ham=5, Cheese=5, Bread=8}\nRecipe name: Spaghetti, Ingredients: {Meat balls=10, Cheese=2, Tomato Sauce=5}\n";

        assertEquals(expected,output);
    }

    @Test
    public void printAverageCalories() {
        FoodItem chocolate = new FoodItem("chocolate", 250);
        FoodItem salt = new FoodItem("salt", 0);
        FoodItem lettuce = new FoodItem("lettuce", 50);
        Data.getFoodItems().add(chocolate);
        Data.getFoodItems().add(salt);
        Data.getFoodItems().add(lettuce);

        int average = Data.getTotal(Data.getFoodItems())/Data.getFoodItems().size();

        assertEquals(100,average);
    }

    @Test
    public void printAverageCaloriesFromOne() {
        FoodItem chocolate = new FoodItem("chocolate", 250);
        Data.getFoodItems().add(chocolate);

        int average = Data.getTotal(Data.getFoodItems())/Data.getFoodItems().size();

        assertEquals(250,average);
    }

    @Test
    public void printMostDryRecipe() {
        ArrayList<Ingredient> temp1 = new ArrayList<>();
        ArrayList<Ingredient> temp2 = new ArrayList<>();

        Ingredient tomatoSauce = new Ingredient("Tomato Sauce", 5, FoodType.LIQUID);
        Ingredient meatBalls = new Ingredient("Meat balls", 10, FoodType.SOLID);
        Ingredient cheese = new Ingredient("Cheese", 2, FoodType.SOLID);
        temp1.add(tomatoSauce);
        temp1.add(meatBalls);
        temp1.add(cheese);

        Ingredient bread = new Ingredient("Bread", 8, FoodType.SOLID);
        Ingredient ham = new Ingredient("Ham", 5, FoodType.SOLID);
        Ingredient cheese2 = new Ingredient("Cheese", 5, FoodType.SOLID);
        temp2.add(bread);
        temp2.add(ham);
        temp2.add(cheese2);

        Recipe spaghetti = new Recipe("Spaghetti", temp1);
        Recipe sandwich = new Recipe("Sandwich", temp2);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        System.setOut(printStream);

        System.out.println(Data.choiceNineMost());

        String output = outputStream.toString();

        String expected = "Sandwich: 3 dry";

        assertEquals(expected,output);
    }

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
        assertTrue(Data.posNum(5));
        assertTrue(Data.posNum(102274));
        assertFalse(Data.posNum(-18));
        assertFalse(Data.posNum(-1822));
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
        assertEquals(442, Data.getTotal(list));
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
        assertEquals(130, Data.getTotal(list)/list.size());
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

        assertEquals(rec, Data.choiceTen(2));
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
        assertEquals(expected, Data.foodItems);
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
        assertEquals(expected, Data.foodItems);
    }

    @Test
    public void equalsTrue() {
        FoodItem newItem = new FoodItem("pizza", 1000);
        FoodItem newItem2 = new FoodItem("pizza", 1000);
        assertTrue(newItem.equals(newItem2));
    }
}