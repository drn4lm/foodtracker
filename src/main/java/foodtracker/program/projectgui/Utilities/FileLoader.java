package foodtracker.program.projectgui.Utilities;

import foodtracker.program.projectgui.Objects.*;
import  foodtracker.program.projectgui.Program.Data;
import foodtracker.program.projectgui.Objects.Ingredient;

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
        Data data = new Data();
        ArrayList<ArrayList<String>> list = new ArrayList<>();
        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) { //checks if the file has another line to read
                String[] str = sc.nextLine().split("\\s+"); //split the contents of the file into a String array
                ArrayList<String> temp = new ArrayList<>();
                for (int i = 0; i < str.length; i++) {
                    temp.add(str[i]); //convert from array to arraylist
                }
                list.add(temp);
            }
            sc.close();
        } catch (IOException ioe) {
            return null;
        }
        for (int i = 1; i < list.size() - 1; i++) { //scans through the arraylist
            if (list.get(i).size() == 1) {
                ArrayList<Ingredient> ingredients = new ArrayList<>(); //initialize ingredient arraylist
                int j = i + 1;
                while(list.get(j).size() == 3) {
                    Ingredient ingr = new Ingredient(list.get(j).get(0), Integer.parseInt(list.get(j).get(1)), FoodType.valueOf(list.get(j).get(2))); //initialize ingredient object and add contents
                    ingredients.add(ingr);
                    j++;
                }
                Recipe recipe = new Recipe(list.get(i).getFirst(), ingredients); //initialize recipe object and add contents of ingredient and the recipe name
            }
            else if (list.get(i).size() == 2) {
                FoodItem foodItem = new FoodItem(list.get(i).getFirst(), Integer.parseInt(list.get(i).get(1))); //initialize fooditem object and add contents
            }
        }
        return data;
    }
}
