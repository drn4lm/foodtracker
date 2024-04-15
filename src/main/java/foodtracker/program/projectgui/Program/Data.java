package foodtracker.program.projectgui.Program;

import foodtracker.program.projectgui.Objects.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Data {
    // protected arraylists of all the foodItems and Recipes
     protected static ArrayList<FoodItem> foodItems = new ArrayList<>();
     protected static ArrayList<Recipe> recipes = new ArrayList<>();

     // getters
    public static ArrayList<FoodItem> getFoodItems() {
         return foodItems;
    }

    public static ArrayList<Recipe> getRecipes() {
        return recipes;
    }

    /**
     * Gets the total of the Integer values in a HashMap
     * @param list of all foodItems
     * @return total of all the calories (values) in the hash added together
     */
    public static int getTotal(ArrayList<FoodItem> list) {
        int total = 0;
        for(FoodItem fi: list) {
            total += fi.getCalories();
        }
        return total;
    }

    /**
     * Checks if inputs are positive mainly for calories and number of items inputs
     * @param i - any integer being tested
     * @return true or false depending on if the number is 0 or higher
     */
    public static boolean posNum(int i) {
        if(i >= 0) {
            return true;
        }
        return false;
    }

    /**
     * Add a foodItem
     * @param item item to add
     */
    public static void choiceOne(FoodItem item) {
        foodItems.add(item);
    }

    public static void choiceTwo() {
        /**
         * Asks for the name of the recipe and the number of ingredients
         * then loops based on that number to get the name and amount of each ingredient
         * stores this information in a temporary HashMap which then gets added to the recipes one
         */
        // initialize variables
        ArrayList<Ingredient> temp = new ArrayList<>();
        int itemsAdded = 0;
        FoodType f = null;
        System.out.println("What is the name of the recipe?");
        String recipeName = Menu.scan.next();
        System.out.println("And how many ingredients will be in this recipe? (must be positive number)");
        int numIngredients = Menu.scan.nextInt();
        if(posNum(numIngredients)) { // runs the data collection if the amount of ingredients is positive using posNum() function
            for(int i = 1; i <= numIngredients; i++) {
                System.out.println("What is the name of ingredient #" + i + "?");
                String ingrName = Menu.scan.next();
                System.out.println("And how many ounces of this item would you like to add? (must be positive number)");
                Menu.scan.nextLine();
                int ingrAmount = Menu.scan.nextInt();
                System.out.println("Is this ingredient solid or liquid? (s or l)");
                String type = Menu.scan.next();
                // sets variable f to solid or liquid depending on user input
                if(type.equalsIgnoreCase("s")) {
                    f = FoodType.SOLID;
                }
                else if(type.equalsIgnoreCase("l")) {
                    f = FoodType.LIQUID;
                }
                boolean ingrExists = false;
                if(posNum(ingrAmount) && f != null) {
                    // takes the information in as an ingredient object and adds it to the temporary ingredients array
                    Ingredient ingr = new Ingredient(ingrName, ingrAmount, f);
                    if(temp.size() > 1) {
                        for (Ingredient in : temp) {
                            // using the extend equals to check if the ing
                            if (in.equals(ingr)) {
                                System.out.println("That ingredient already exists!");
                                ingrExists = true;
                            }
                        }
                    }
                    if(!ingrExists) {
                        temp.add(ingr);
                        itemsAdded++;
                    }
                }
            }
            // checks if every ingredient was added with no errors
            if(itemsAdded == numIngredients) {
                // prints success message and makes it into a recipe object and adds it to the recipes arraylist
                System.out.println("FoodTracker.Program.Objects.Recipe added!\n");
                Recipe newRecipe = new Recipe(recipeName, temp);
                recipes.add(newRecipe);
            }
        }
        else {
            System.out.println("That's not a valid number!");
        }
    }

    /**
     * Remove a food item from the list by using a
     * @param item to remove from the arraylist
     */
    public static void choiceThree(String item) {
        /**
         * Loops through the foodItems arraylist to find the item with that name
         * once found, prints a success message and removes it from the arraylist
         */
        for (int i = 0; i<foodItems.size(); i++) {
            if(foodItems.get(i).getName().equals(item)) {
                foodItems.remove(foodItems.get(i));
                System.out.println("Food item successfully removed.");
            }
        }
    }


    public static void choiceFour() {
        String itemName = ""; //initialize empty string for later use
        //allow user to choose whether they want to add or remove from a recipe
        System.out.println("Would you like to add or remove an item from a recipe? (a/r)");
        String userChoice = Menu.scan.next();
        if (userChoice.equalsIgnoreCase("a")) { //if they want to add
            int itemsAdded = 0;
            System.out.println("How many items would you like to add?");
            int itemAmount = Menu.scan.nextInt();
            System.out.println("Which recipe would you like to add these items to?");
            String recipeName = Menu.scan.next();
            for(Recipe r: recipes) {
                if (r.getRecipeName().equals(recipeName) && posNum(itemAmount)) { //if the users recipe exists and they entered a positive number
                    FoodType f = null;
                    for (int j = 1; j <= itemAmount; j++) { //loop the number of times the user wants to add an item
                        // uses the same technique as choice 2, except it appends to an existing recipe instead of creating a new one
                        System.out.println("What is the name of ingredient #" + j + "?");
                        String ingrName = Menu.scan.next();
                        System.out.println("And how many ounces of this item would you like to add?");
                        int ingrAmount = Menu.scan.nextInt();
                        System.out.println("Is this ingredient solid or liquid? (s or l)");
                        String type = Menu.scan.next();
                        if(type.equalsIgnoreCase("s")) {
                            f = FoodType.SOLID;
                        }
                        else if(type.equalsIgnoreCase("l")) {
                            f = FoodType.LIQUID;
                        }
                        if (posNum(ingrAmount)) {
                            Ingredient ingr = new Ingredient(ingrName, ingrAmount, f);
                            Boolean ingrExists = false;
                            for (Ingredient in : r.getIngredients()) {
                                if (in.equals(ingr)) {
                                    System.out.println("That ingredient already exists!");
                                    ingrExists = true;
                                }
                            }
                            if(!ingrExists) {
                                r.getIngredients().add(ingr);
                                itemsAdded++;
                            }
                        } else {
                            System.out.println("Ounces has to be positive!\n");
                        }
                    }
                    if (itemsAdded == itemAmount) {
                        System.out.println("Successfully added item(s) to the recipe.\n");
                    }
                } else { //invalid input
                    System.out.println("Invalid input!");
                }
            }
        }
        else if (userChoice.equalsIgnoreCase("r")) { //else if they want to remove
            System.out.println("Which recipe would you like to remove an item from?"); //take input for what recipe they would like to remove from
            String recipeName = Menu.scan.next();

            /**
             * Searches inside the recipe for the designated food item and removes it if found
             * otherwise, prints out error messages
             */
            for(Recipe r: recipes) {
                if (r.getRecipeName().equals(recipeName)) {
                    System.out.println("What item would you like to remove?");
                    itemName = Menu.scan.next();
                    for (int i = 0; i < r.getIngredients().size(); i++) {
                        if (r.getIngredients().get(i).getName().equals(itemName)) {
                            r.getIngredients().remove(r.getIngredients().get(i));
                            System.out.println("Item succesfully removed");
                            return;
                        }
                    }
                    System.out.println("Item not found.");
                }
                else {
                    System.out.println("FoodTracker.Program.Objects.Recipe doesn't exist.");
                }
            }
        }
        else {
            System.out.println("Your choice must be either add or remove.");
        }
    }

    /**
     * Change the amount of an item used in a recipe
     * @param recipeName recipe to be changed
     * @param itemName item to be changed
     * @param itemAmnt amount the item should be changed to
     */
    public static void choiceFive(String recipeName, String itemName, int itemAmnt) {
        // loops through the recipe list to find the recipe given
        for(int i = 0; i < recipes.size(); i++) {
            if (recipes.get(i).getRecipeName().equals(recipeName)) {
                // once found, finds the ingredient in that recipe that matches the one given
                for(int j = 0; j < recipes.get(i).getIngredients().size(); j++) {
                    if (recipes.get(i).getIngredients().get(j).getName().equals(itemName)) {
                        // then uses the setter to alter its amount to the amount given
                        recipes.get(i).getIngredients().get(j).setAmount(itemAmnt);
                        System.out.println("Successfully altered item.");
                    } else {
                        System.out.println("That item does not exist.");
                    }
                }
            } else {
                System.out.println("That recipe does not exist.");
            }
        }
    }

    public static double choiceEight() {
        if (getTotal(foodItems) == 0) {
            return 0;
        } else {
            return ((double)getTotal(foodItems)/foodItems.size());
        }
    }

    /**
     * Scans through the recipe arraylist and ingredient arraylist
     * Counts how many dry ingredients are in each recipe
     * Compares the amount of dry ingredients between recipes
     * Finds the recipe with the most dry ingredients
     */
    public static String choiceNineMost() {
        HashMap<String, Integer> dryIngredient= new HashMap<>(); //create a new ingredient arraylist for dry ingredients
        int numDry = 0; //amount of dry ingredients
        for (int i = 0; i < recipes.size(); i++) {
            ArrayList<Ingredient> temp = recipes.get(i).getIngredients();
           for (int j = 0; j < temp.size(); j++) {
               if (temp.get(j).getType() == FoodType.SOLID) {
                   numDry++; //if the ingredient scanned is of type SOLID, numDry adds 1
               }
           }
           dryIngredient.put(recipes.get(i).getRecipeName(), numDry); //adds the ingredients into dry ingredients arraylist
            numDry = 0;
        }

        String highest = Collections.max(dryIngredient.entrySet(), Map.Entry.comparingByValue()).getKey(); //finds the recipe with the highest numDry
        int amount = Collections.min(dryIngredient.entrySet(), Map.Entry.comparingByValue()).getValue();
        return highest;
    }

    /**
     * Scans through the recipe arraylist and ingredient arraylist
     * Counts how many dry ingredients are in each recipe
     * Compares the amount of dry ingredients between recipes
     * Finds the recipe with the least dry ingredients
     */
    public static String choiceNineLeast() {
        HashMap<String, Integer> wetIngredient= new HashMap<>();
        int numWet = 0;
        for (int i = 0; i < recipes.size(); i++) {
            ArrayList<Ingredient> temp = recipes.get(i).getIngredients();
            for (int j = 0; j < temp.size(); j++) {
                if (temp.get(j).getType() == FoodType.LIQUID) {
                    numWet++;
                }
            }
            wetIngredient.put(recipes.get(i).getRecipeName(), numWet);
            numWet = 0;
        }

        String lowest = Collections.min(wetIngredient.entrySet(), Map.Entry.comparingByValue()).getKey(); //finds the recipe with the lowest numDry
        int amount = Collections.min(wetIngredient.entrySet(), Map.Entry.comparingByValue()).getValue();
        return lowest;
    }
    /**
     * @param minAmount
     * Scans through the FoodTracker.Program.Objects.Recipe arraylist and finds the recipe with the minimum amount of ingredients
     * @return the arraylist that contains the recipes that meet the above condition
     */
    public static ArrayList<Recipe> choiceTen(int minAmount) {
        ArrayList<Recipe> recipesAbove = new ArrayList<>(); //arraylist for the recipes that meet the condition
        for(Recipe r: recipes) { //for recipes in FoodTracker.Program.Objects.Recipe
            if(r.getIngredients().size() >= minAmount) { //if the size of the ingredients arraylist is greater than or equal to the minimum amount
                recipesAbove.add(r); //the recipe of that ingredient arraylist is appended
            }
        }
        return recipesAbove;
    }
}
