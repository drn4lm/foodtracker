package foodtracker.program.projectgui.Program;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        if (args.length > 2) { //command line argument can only be 1
            System.err.println("Expected one command line argument for filename to load from.");
        }
        if (args.length == 1) { //verifies that the command line argument is 1
            String filename = args[0];
            File file = new File(args[0]);
            if (!file.exists() || !file.canRead()) { //verifies that the file can be read and exists
                System.err.println("Can not load from the file " + filename);
                System.exit(1);
            }
        }
        Menu.main(null); //runs the menu if all conditions are satisfied
    }
}
