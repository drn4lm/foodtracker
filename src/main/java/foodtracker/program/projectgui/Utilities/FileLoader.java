package foodtracker.program.projectgui.Utilities;

import foodtracker.program.projectgui.Objects.*;
import foodtracker.program.projectgui.Program.Data;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileLoader {
    /**
     * @param file
     * Reads all contents of the file and stores them into a String array
     * Convert the String array into a String arraylist
     * Scan through the String arraylist and sort the contents into their respective categories
     * @return data
     */
    public static Data load(File file) {
        Data data = new Data(); //initialize new data
        String[] foodsTemp = null; //empty string arrays to store contents of .txt
        String[] recipesTemp = null;
        try {
            Scanner sc = new Scanner(file); //one scanner for food and recipe
            Scanner fc = new Scanner(file);
            ArrayList<String> foodList = new ArrayList<>();
            ArrayList<String> recipeList = new ArrayList<>();
            while (sc.hasNextLine()) { //checks if the file has another line to read
                String line = sc.nextLine().trim();
                if (line.equals("Food Items")) {
                    while (sc.hasNextLine()) {
                        String foodItemLine = sc.nextLine().trim();
                        if (foodItemLine.equals("Recipes")) { //if food scanner detects Recipe, ends food scanner
                            break;
                        }
                        foodList.add(foodItemLine);
                    }
                }
            }
            while (fc.hasNextLine()) {
                String line = fc.nextLine().trim();
                if (line.equals("Recipes")) {
                    while (fc.hasNextLine()) {
                        String recipeLine = fc.nextLine().trim();
                        recipeList.add(recipeLine);
                    }
                }
            }
            foodsTemp = foodList.toArray(new String[0]); //convert arraylists to arrays
            recipesTemp = recipeList.toArray(new String[0]);

            fc.close();
            sc.close();
        } catch (IOException ioe) {
            return null;
        }
        for (int i = 0; i < foodsTemp.length; i++) {
            String[] foods = foodsTemp[i].split(",\\s*"); //get an index from food array and break it down
            FoodItem newFood = new FoodItem(foods[0], Integer.parseInt(foods[1])); //store each index as a new FoodItem
            Data.getFoodItems().add(newFood);
        }
        for (int z = 0; z < recipesTemp.length; z++) {
            if (!recipesTemp[z].contains(",")) { //if line contains "," it is an ingredient
                ArrayList<Ingredient> ingrList = new ArrayList<>();
                for (int j = z+1; j < recipesTemp.length; j++) {
                    while (recipesTemp[j].contains(",")) { //runs until a non ingredient is detected
                        String[] ingr = recipesTemp[j].split(",\\s*");
                        if (ingr[2].equals("SOLID")) { //adds ingredient to arraylist
                            Ingredient newIngr = new Ingredient(ingr[0], Integer.parseInt(ingr[1]), FoodType.SOLID);
                            ingrList.add(newIngr);
                        }
                        else if (ingr[2].equals("LIQUID")) {
                            Ingredient newIngr = new Ingredient(ingr[0], Integer.parseInt(ingr[1]), FoodType.LIQUID);
                            ingrList.add(newIngr);
                        }
                        if (!recipesTemp[z].contains(",")) {
                            break;
                        }
                    }
                }
                Recipe newRecipe = new Recipe(recipesTemp[z], ingrList); //creates new Recipe
                Data.getRecipes().add(newRecipe);
            }
        }
        return data;
    }
}