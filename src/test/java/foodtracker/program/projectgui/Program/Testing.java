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

class Testing {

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
        HashMap<String, Integer> actualFoods = new HashMap<>();
        HashMap<String, Integer> expectedFoods = new HashMap<>();
        expectedFoods.put("Chips", 170);
        FoodItem newFood = new FoodItem("Chips", 170);
        Data.getFoodItems().add(newFood);
        assertEquals(expectedFoods, actualFoods);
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
    public void printMinIngredientsFrom3() {
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp1 = new HashMap<>();
        HashMap<String,Integer> temp2 = new HashMap<>();
        HashMap<String,Integer> temp3 = new HashMap<>();
        temp1.put("Tomato Sauce", 5);
        temp1.put("Meat balls", 10);
        temp1.put("Cheese", 2);
        temp2.put("Bread", 8);
        temp2.put("Ham", 5);
        temp2.put("Cheese", 5);
        temp2.put("Lettuce", 4);
        temp3.put("Crackers", 2);
        temp3.put("Marshmallows", 2);
        recipes.put("Spaghetti", temp1);
        recipes.put("Sandwich", temp2);
        recipes.put("Smores", temp3);
        String expected = "Recipe name: Smores, Number of ingredients: 2";
        String actual = FoodTracker.printMinIngredients(recipes);
        assertEquals(expected,actual);
    }

    @Test
    public void printMinIngredientsWithDuplicates() {
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp1 = new HashMap<>();
        HashMap<String,Integer> temp2 = new HashMap<>();
        temp1.put("Tomato Sauce", 5);
        temp1.put("Meat balls", 10);
        temp1.put("Cheese", 2);
        temp2.put("Bread", 8);
        temp2.put("Ham", 5);
        temp2.put("Cheese", 5);
        recipes.put("Spaghetti", temp1);
        recipes.put("Sandwich", temp2);
        String expected = "Recipe name: Sandwich, Number of ingredients: 3";
        String actual = FoodTracker.printMinIngredients(recipes);
        assertEquals(expected,actual);
    }

    @Test
    public void printMinIngredientsFrom1() {
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp1 = new HashMap<>();
        temp1.put("Secret sauce", 500);
        temp1.put("Zebra teeth", 1000);
        temp1.put("Frog eyes", 250);
        temp1.put("Scorpions", 300);
        temp1.put("Car battery acid", 200);
        temp1.put("Toe nails", 100);
        recipes.put("Forbidden stew", temp1);
        String expected = "Recipe name: Forbidden stew, Number of ingredients: 6";
        String actual = FoodTracker.printMinIngredients(recipes);
        assertEquals(expected,actual);
    }

    @Test
    public void removeValidFoodItem() { //testing a food item that can be removed
        HashMap<String,Integer> actual = new HashMap<>();
        HashMap<String,Integer> expected = new HashMap<>();
        actual.put("pizza", 1000);
        actual.put("burger",500);
        expected.put("pizza", 1000);
        String foodItemRemove = "burger";
        actual = FoodTracker.choiceThree(actual, foodItemRemove);
        assertEquals(expected, actual);
    }

    @Test
    public void removeInvalidFoodItem() { //testing a food item that cannot be removed
        HashMap<String,Integer> actual = new HashMap<>();
        HashMap<String,Integer> expected = new HashMap<>();
        actual.put("pizza", 1000);
        actual.put("burger",500);
        expected.put("pizza", 1000);
        expected.put("burger",500);
        String foodItemRemove = "ravioli";
        actual = FoodTracker.choiceThree(actual, foodItemRemove);
        assertEquals(expected, actual);
    }

    @Test
    public void changeItemAmountValid() { //change a valid item in a recipe
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp = new HashMap<>();
        temp.put("dough", 5);
        temp.put("cheese",3);
        temp.put("sauce",2);
        recipes.put("pizza", temp);
        String recipeName = "pizza";
        String itemName = "cheese";
        int itemAmnt = 4;
        HashMap<String, HashMap<String, Integer>> expected = new HashMap<>();
        temp.put("cheese", 4);
        expected.put("pizza", temp);
        assertEquals(expected, FoodTracker.choiceFive(recipes, recipeName, itemName, itemAmnt));
    }

    @Test
    public void changeItemAmountInvalidRecipe() { //change the items of an invalid recipe
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp = new HashMap<>();
        temp.put("dough", 5);
        temp.put("cheese",3);
        temp.put("sauce",2);
        recipes.put("pizza", temp);
        String recipeName = "burger";
        String itemName = "cheese";
        int itemAmnt = 4;
        HashMap<String, HashMap<String, Integer>> expected = new HashMap<>(); //expected should now be the same as recipes
        expected.put("pizza", temp);
        assertEquals(expected, FoodTracker.choiceFive(recipes, recipeName, itemName, itemAmnt));
    }

    @Test
    public void changeItemAmountInvalidItem() { //the item given by the user in invalid, so recipes should remain the same
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp = new HashMap<>();
        temp.put("dough", 5);
        temp.put("cheese",3);
        temp.put("sauce",2);
        recipes.put("pizza", temp);
        String recipeName = "pizza";
        String itemName = "salt";
        int itemAmnt = 4;
        HashMap<String, HashMap<String, Integer>> expected = new HashMap<>(); //expected should now be the same as recipes
        expected.put("pizza", temp);
        assertEquals(expected, FoodTracker.choiceFive(recipes, recipeName, itemName, itemAmnt));
    }

    @Test
    public void addTwoItemsToValidRecipe() { //adding two items to a recipe
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp1 = new HashMap<>();
        String itemName = ""; //blank string in case user chooses remove
        temp1.put("buns", 2);
        temp1.put("patty",1);
        recipes.put("burger",temp1); //create recipes
        String userChoice = "add"; //users input for choice of adding or removing
        HashMap<String,Integer> temp2 = new HashMap<>(); //this map contains items to add
        temp2.put("lettuce",1);
        temp2.put("mayo",1);
        HashMap<String,Integer> temp3 = new HashMap<>(); //used to create expected hashmap
        temp3.putAll(temp1);
        temp3.putAll(temp2);
        HashMap<String, HashMap<String, Integer>> expected = new HashMap<>();
        expected.put("burger",temp3);
        assertEquals(expected, FoodTracker.choiceFour(recipes, userChoice, "burger", temp2, itemName));
    }

    @Test
    public void RemoveItemPatty() { //removing patty from burger
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String,Integer> temp1 = new HashMap<>();
        String itemName = "patty"; //user wants to remove patty
        temp1.put("buns", 2);
        temp1.put("patty",1);
        recipes.put("burger",temp1); //create recipes
        String userChoice = "remove"; //users input for choice of adding or removing
        HashMap<String,Integer> temp2 = new HashMap<>(); //used to create expected hashmap
        temp1.remove("patty");
        HashMap<String, HashMap<String, Integer>> expected = new HashMap<>();
        expected.put("burger",temp1);
        assertEquals(expected, FoodTracker.choiceFour(recipes, userChoice, "burger", temp2, itemName));
    }
}