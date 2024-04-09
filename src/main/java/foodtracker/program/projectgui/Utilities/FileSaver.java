package foodtracker.program.projectgui.Utilities;

import foodtracker.program.projectgui.Objects.*;
import foodtracker.program.projectgui.Program.Data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver extends Data {
    /**
     * @param file
     * Creates a new file with the name "file"
     * Scans through the FoodTracker.Program.Objects.FoodItem and FoodTracker.Program.Objects.Recipe arraylist and formats them in a comma separated file
     * If the above is successful
     * @return true
     */

    public static boolean save(File file) {
        try(FileWriter fw = new FileWriter(file)) {
            fw.write("Food Items\n");
            for (FoodItem foodItems: Data.getFoodItems()) { //for items in FoodTracker.Program.Objects.FoodItem arraylist
                fw.write(String.format("%s , %s%n", foodItems.getName(), foodItems.getCalories())); //formats contents into fw.write
            }
            fw.write("Recipes\n");
            for (Recipe recipes: Data.getRecipes()) { //for items in FoodTracker.Program.Objects.Recipe arraylist
                fw.write(String.format("%s%n", recipes.getRecipeName())); //format the recipe name into fw.write
                for (Ingredient ingredient: recipes.getIngredients()) { //for items in FoodTracker.Program.Objects.Ingredient arraylist
                    fw.write(ingredient.getName() + " , " + ingredient.getAmount() + ", " + ingredient.getType() + "\n"); //format all ingredients into fw.write
                }
            }
        } catch (IOException ioe) {
            return false;
        }
        return true;
    }
}
