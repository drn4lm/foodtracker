package foodtracker.program.projectgui.Program;

import foodtracker.program.projectgui.Objects.*;
import foodtracker.program.projectgui.Utilities.FileLoader;
import foodtracker.program.projectgui.Utilities.FileSaver;

import java.io.File;
import java.util.Scanner;

/**
 * Code by Maher Suleiman, Muhammad Ali Shafique, and Darren Lam
 * This program tracks any food item with its calories or recipe with amount of ingredients that the user inputs
 * they can manipulate the data either by adding/removing items or by changing amounts
 * They can also output the current items they have added
 * The program loops until they want to exit and when it runs again the list clears
 */


public class Menu {
    public static Scanner scan = new Scanner(System.in); //global scanner

    public static void main(String[] args) {
        // loops until the user wants to stop the program
        while(true) {
            // prints out all the options to the user
            System.out.println(
                "What would you like to do? (choose a number from 1-10)\n" +
                "\nInput New FoodTracker.FoodTracker.Program.Program.Data:\n" +
                "1) Input new food item with calories\n" +
                "2) Input a new recipe for a food item with ingredients\n" +
                "\nChange FoodTracker.FoodTracker.Program.Program.Data:\n" +
                "3) Remove food item\n" +
                "4) Add/Remove items in a recipe\n" +
                "5) Change amount of item used in a recipe\n" +
                "\nOutputs:\n" +
                "6) All food items w/ calories or all recipes\n" +
                "7) Total calories in food items added\n" +
                "8) The average calories per food item entered\n" +
                "9) The most or least dry recipe\n" +
                "10) All recipes over a custom amount of ingredients\n" +
                "\nFile Manager:\n" +
                "11) Save to file\n" +
                "12) Load from file");
            int choice = scan.nextInt();

            if(choice == 1) { //if the user chooses option 1
                /**
                 * asks the user for the food name and amount of calories and
                 * adds them to the hashmap of food items
                 */
                System.out.println("What is the name of the food item?");
                String foodName = scan.next();
                System.out.println("And how many calories does the item have? (must be positive number)");
                int calAmount = scan.nextInt();
                if(Data.posNum(calAmount)) {
                    FoodItem newItem = new FoodItem(foodName, calAmount);
                    Boolean itemExists = false;
                    for(FoodItem f: Data.getFoodItems()) {
                        if(f.equals(newItem)) {
                            System.out.println("That food item already exists!");
                            itemExists = true;
                        }
                    }
                    if(!itemExists) {
                        Data.getFoodItems().add(newItem);
                    }
                }
            }

            else if (choice == 2) { //if the user chooses option 2, calls data method for choice 2
                Data.choiceTwo();
            }

            else if (choice == 3) { //if the user chooses option 3
                System.out.println("What food item would you like to remove?");
                String foodItemRemove = scan.next().toLowerCase();
                Data.choiceThree(foodItemRemove);
            }

            else if (choice == 4) { //if the user chooses option 4
                Data.choiceFour();
            }

            else if (choice == 5) {
                System.out.println("Which recipe would you like to alter?");
                String recipeName = scan.next();
                System.out.println("Which item would you like to alter?");
                String itemName = scan.next();
                System.out.println("How much of this ingredient do you want?");
                int itemAmnt = scan.nextInt();
                Data.choiceFive(recipeName, itemName, itemAmnt);
            }


            /**
             * Asks the user if they want to print out all the food items or recipes
             * Iterates through each hashmap
             * Prints all items through each iteration
             */
            else if (choice == 6) {
                System.out.println("Would you like to print the all food items or the all the recipes? (1/2)");
                String input = scan.next();
                if (input.equals("1")) {
                    for(FoodItem f: Data.getFoodItems()) {
                        System.out.println(f.toString());
                    }
                }
                else if (input.equals("2")) {
                    for(Recipe r: Data.getRecipes()) {
                        System.out.println(r.toString());
                    }
                }
                else {
                    System.out.println("Invalid input!");
                }
            }

            // both 7 and 8 use the getTotal function and prints out the total in 7 and divides it by the amount of food items in 8 to get the average
            else if(choice == 7) {
                System.out.println("The total calories of all food items added is " + Data.getTotal(Data.getFoodItems()) + ".");
            }

            else if(choice == 8) {
                System.out.println("The average calories per food item is " + (Data.getTotal(Data.getFoodItems())/Data.getFoodItems().size()));
            }

            else if (choice == 9) { // choosing option 9
                System.out.println("Would you like to find the most or least dry recipe? (m/l)");
                String userChoice = scan.next();
                // calls most or least functions from data depending on input
                if (userChoice.equalsIgnoreCase("m")) {
                    System.out.println(Data.choiceNineMost());
                } else if (userChoice.equalsIgnoreCase("l")) {
                    System.out.println(Data.choiceNineLeast());
                } else {
                    System.out.println("Invalid input!");
                }
            }

            else if (choice == 10) { // choosing option 10
                /**
                 * Asks the user for a minimum amount that the recipes have to reach
                 * then calls the data function that grabs all the recipes that suffice the condition
                 */
                System.out.println("What number do you choose for the minimum amount of ingredients? (must be positive)");
                int minIngr = scan.nextInt();
                System.out.println("Here are all the recipes with " + minIngr + " or more ingredients:");
                for(Recipe r: Data.choiceTen(minIngr)) {
                    System.out.println(r.toString());
                }
            }

            // Asks for the filename that they want it saved as and then calls the save function to write it to a file
            else if (choice == 11) {
                System.out.println("Enter filename: ");
                String input = scan.next();
                save(input);
            }
            // Asks for the filename that they want loaded and then calls the load function to write it to the arraylists
            else if (choice == 12) {
                System.out.println("Enter filename: ");
                String input = scan.next();
                load(input);
            }
            else {
                System.out.println("That's not a valid choice!");
            }


            /**
             * Asks the user after every option if they would like to continue the program
             * If they enter an "n", then the code breaks and prints a goodbye message
             */
            System.out.print("Would you like to continue? (y/n): ");
            String cont = scan.next();
            if(cont.equals("n")) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    /**
     * @param input
     * Scans for the file with the name "input"
     * Runs util.FileLoader
     */
    private static void load(String input) {
        File file;
        do {
            file = new File(input);
        } while (!file.exists() || !file.canRead()); //checks if the file exists and can be read
        FileLoader.load(file); //runs the util.FileLoader
        System.out.println("All contents have been loaded.");
    }

    /**
     * @param input
     * Creates a new file with the name "input"
     * Writes the contents of FoodTracker.FoodTracker.Program.Program.Data to the file
     */
    private static void save(String input) {
        File file;
        do {
            file = new File(input); //creates new file
        } while (file.exists() && !file.canWrite()); //checks if the file exists and can be written to
        if (FileSaver.save(file)) { //if the boolean is true, system enters a confirmation message
            System.out.printf("Successfully saved to file %s%n", input);
        }
        else { //prints out an error message if the util.FileSaver boolean is false
            System.err.printf("Failed to save to file %s%n", input);
        }
    }
}
