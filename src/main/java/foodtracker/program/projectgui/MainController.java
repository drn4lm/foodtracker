package foodtracker.program.projectgui;

// imports
import foodtracker.program.projectgui.Objects.*;
import foodtracker.program.projectgui.Program.Data;
import foodtracker.program.projectgui.Utilities.FileLoader;
import foodtracker.program.projectgui.Utilities.FileSaver;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;

public class MainController extends Data {

    // variables
    @FXML
    private RadioButton addFood, selectFood, addRecipe, selectRecipe, addIngr, removeIngr, solid, liquid; // selection buttons

    @FXML
    private TextField foodAddItem, calories, recipeName, ingrName, ounces, changeCalories, ingrName2; //input boxes

    @FXML
    private ChoiceBox<String> selectFoodItem, selectRecipeItem; //drop down menus

    @FXML
    private Label status, status2, foodItemList, foodItemOutput, recipeOutput; //output fields

    /**
     * initalizes the toggle groups of all the buttons so that there can only be one selected at a time
     * used to check if a button is pressed for inputs
     */
    @FXML
    public void initialize() {
        ToggleGroup foodSelect = new ToggleGroup(); // creates new togglegroup
        ToggleGroup recipeSelect = new ToggleGroup();
        ToggleGroup ingrSelect = new ToggleGroup();
        ToggleGroup type = new ToggleGroup();
        addFood.setToggleGroup(foodSelect); // adds each radiobutton into a specific togglegroup
        selectFood.setToggleGroup(foodSelect);
        addRecipe.setToggleGroup(recipeSelect);
        selectRecipe.setToggleGroup(recipeSelect);
        addIngr.setToggleGroup(ingrSelect);
        removeIngr.setToggleGroup(ingrSelect);
        solid.setToggleGroup(type);
        liquid.setToggleGroup(type);
    }

    /**
     * adds a foodItem to the FoodItems list if the radiobutton is selected
     * if not, sets the status box to an error message
     * Adds the foodItem to the choicebox to select it for changing data
     */
    @FXML
    public void addFood() {
        if (addFood.isSelected()) {
            FoodItem temp = new FoodItem(foodAddItem.getText(), Integer.parseInt(calories.getText())); // creates new FoodItem object with the input boxes
            foodItems.add(temp);
            selectFoodItem.getItems().add(temp.getName());
            status.setText("Successfully added!");
            foodItemList.setText(printFoodItems()); // updates the list of foodItems with the updated arraylist
        } else {
            status.setText("Failed!");
        }
    }

    /**
     * removes the selected foodItem in the choicebox from the foodItems list
     * also removes it from the list displayed and the choicebox
     */
    @FXML
    public void removeFoodItem() {
        if (selectFood.isSelected()) {
            String name = selectFoodItem.getValue();
            choiceThree(name);
            selectFoodItem.getItems().remove(name);
            status.setText("Successfully removed!"); // success message
            foodItemList.setText(printFoodItems()); // updates the visible list

        } else { // error message if called without the button selected
            status.setText("Failed!");
        }
    }

    /**
     * Uses the data getTotal function to display the total calories to the application
     * sets a success message as well
     */
    @FXML
    public void printCalories() {
        foodItemOutput.setText("Calories: " + Data.getTotal(Data.getFoodItems()));
        status.setText("Success!");
    }

    /**
     * Uses the same technique as printCalories to display the average calories
     */
    @FXML
    public void printAvgCalories() {
        if(foodItems.size() > 0) {
            foodItemOutput.setText("Average Calories: " + (Data.getTotal(Data.getFoodItems()) / Data.getFoodItems().size()));
            status.setText("Success!");
        }
        else {
            status2.setText("List of food items is empty!");
        }
    }

    /**
     * Changes the calories of the selected food item
     * only if the radio button is selected and calls the setCalories setter to the input
     * displays success message when successful
     */
    @FXML
    public void changeCals() {
        if (selectFood.isSelected()) {
            String name = selectFoodItem.getValue();
            for (FoodItem I : foodItems) {
                if (I.getName().equals(name)) {
                    I.setCalories(Integer.parseInt(changeCalories.getText()));
                }
            }
            status.setText("Success!");
            foodItemList.setText(printFoodItems()); // updates the foodItem in the displayed list with the new calorie amount
        }
    }

    /**
     * Creates a new recipe with the name given in the textfield
     * Adds it to the recipes list and the display list
     */
    @FXML
    void addRecipe() {
        if (addRecipe.isSelected()) {
            // creates a new recipe object with a blank ingredient list to be added to
            Recipe newRecipe = new Recipe(recipeName.getText(), new ArrayList<>());
            recipes.add(newRecipe);
            selectRecipeItem.getItems().add(recipeName.getText());
            status2.setText("Success!"); // success message
        }
    }

    /**
     * Adds an ingredient to a selected recipe in the choicebox
     * Checks for both the select recipe and add ingredient buttons are selected
     * Creates an ingredient with the inputs and adds it to the corresponding recipe
     */
    @FXML
    void addIngredient() {
        if (selectRecipe.isSelected()) {
            Ingredient temp = null;
            String name = selectRecipeItem.getValue();
            if (addIngr.isSelected()) {
                // makes a new ingredient based on if solid or liquid was selected
                if (solid.isSelected()) {
                     temp = new Ingredient(ingrName.getText(), Integer.parseInt(ounces.getText()), FoodType.SOLID);
                } else if (liquid.isSelected()) {
                     temp = new Ingredient(ingrName.getText(), Integer.parseInt(ounces.getText()), FoodType.LIQUID);
                } else {
                    status2.setText("Failed!");
                    return;
                }
                // searches for the recipe and adds the ingredient once found
                for (Recipe r: recipes) {
                    if (r.getRecipeName().equals(name)) {
                        r.getIngredients().add(temp);
                        status2.setText("Successfully added!"); // success message
                    }
                }
            } else {
                status2.setText("Failed!");
            }
        } else {
            status2.setText("Failed!");
        }
    }

    /**
     * Removes an ingredient from the selected recipe by removing it from the ingredients list
     * Checks for select recipe again as well as remove ingredient instead
     * Creates a temporary ingredient that matches the stats of the one requested and removes it from the recipe
     */
    @FXML
    void removeIngredient() {
        if (selectRecipe.isSelected()) {
            Ingredient temp = null;
            String name = selectRecipeItem.getValue();
            if (removeIngr.isSelected()) {
                if (solid.isSelected()) {
                    temp = new Ingredient(ingrName2.getText(), Integer.parseInt(ounces.getText()), FoodType.SOLID);
                } else if (liquid.isSelected()) {
                    temp = new Ingredient(ingrName2.getText(), Integer.parseInt(ounces.getText()), FoodType.LIQUID);
                } else {
                    status2.setText("Failed!");
                    return;
                }
                for (Recipe r: recipes) {
                    if (r.getRecipeName().equals(name)) {
                        r.getIngredients().remove(temp);
                        status2.setText("Successfully removed!");
                    }
                }
            } else {
                status2.setText("Failed!");
            }
        } else {
            status2.setText("Failed!");
        }
    }

    // sets the recipe display to the toString function of the recipes list
    @FXML
    void printIngredients() {
        recipeOutput.setText(printRecipes());
    }


    // sets the recipe display to the least dry function from data
    @FXML
    void leastDry() {
        recipeOutput.setText(choiceNineLeast());
    }

    // sets the recipe display to the most dry function from data
    @FXML
    void mostDry() {
        recipeOutput.setText(choiceNineMost());
    }


    /**
     * Opens a filechooser to select a file to load, then calls FileLoader to load everything from it
     */
    @FXML
    void load() {
        // uses the fileChooser object to open a file chooser and sets the title and file name
        FileChooser fc= new FileChooser();
        fc.setTitle("Load txt file");
        File file = fc.showOpenDialog(new Stage());
        // checks for errors such as no file selected, file not existing, and selection not being a file
        if (file == null) {
            status.setText("No file selected to open!");
        }
        if (!file.exists()) {
            status.setText("File doesn't exist!");
        }
        if (!file.isFile()) {
            status.setText("That's not a file!");
        }
        // uses the fileloader with the file chosen as the parameter, then sets the status to a success message
        FileLoader.load(file);
        foodItemList.setText(printFoodItems());
        selectFoodItem.getItems().removeAll();
        selectRecipeItem.getItems().removeAll();
        for (FoodItem I: foodItems) {
            selectFoodItem.getItems().add(I.getName());
        }
        for (Recipe R: recipes) {
            selectRecipeItem.getItems().add(R.getRecipeName());
        }
        status2.setText("File loaded!");
    }

    /**
     * Like the load function, uses a file chooser to choose where ever they want to save it to
     * checks for the same errors, however calls the FileSaver class' method to write the current data to the filename given
     */
    @FXML
    void save() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save txt file");
        fc.setInitialFileName("file.csv");
        File file = fc.showSaveDialog(new Stage());
        if (file == null) {
            status.setText("No file selected to save to!");
        }
        if (file.exists()) {
            if (!file.isFile()) {
                status.setText("File " + file.getName() + " is not a file!");
            }
        }
        if(FileSaver.save(file)) {
            status2.setText("File saved!");
        }
        else {
            status.setText("Error occurred!");
        }
    }

    /**
     * creates an about window that is opened when clicked on in the menu tabs
     * displays the info of the application as well as our information
     */
    @FXML
    void about() {
        // uses the alert object to make an information popup and sets its title and header
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("About");
        a.setHeaderText("About FoodTracker");
        // sets the content to a string containing info on the author and the program
        a.setContentText("Authors: Maher Suleiman, Muhammad Ali-Shafique, and Darren Lam\n" +
                "Emails: maher.suleiman@ucalgary.ca, muhammad.shafique1@ucalgary.ca, darren.lam2@ucalgary.ca\n" +
                "Tracks recipes or individual food items entered in through their respective tabs. \n" +
                "Select an item through the choice box to modify it or for outputs on the right");
        a.showAndWait();
    }

    // uses platform.exit() to close out of the program when the quit option is chosen in file
    @FXML
    void quit() {
        Platform.exit();
    }

    /**
     * Helper method to print out all fooditems in a clean format
     * @return the text of all foodItem info
     */
    private String printFoodItems() {
        String text = "";
        for (FoodItem I: foodItems) {
            text += I.toString();
        }
        return text;
    }

    /**
     * Helper method to print out all recipes
     * @return the text of all recipe info
     */
    private String printRecipes() {
        String text = "";
        for (Recipe I: recipes) {
            text += I.toString();
        }
        return text;
    }
}