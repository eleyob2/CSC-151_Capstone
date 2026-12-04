/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

import java.util.Scanner;
import java.io.File;
import java.awt.Desktop;
import java.io.IOException;
import java.util.GregorianCalendar;

public class Main {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        
        File saveFile = new File("workoutSession.wrkt");
        User mainUser = new User("null", 0, 0);
        
        // ftue
        if (!saveFile.exists()) {
            System.out.print("Hello there.\nPlease create an account.");
            newUser();
        }
        else {
            System.out.println("Press 1 to create an account or 2 to log in.");
            int option = input.nextInt();
            switch(option){
                case 1 -> {
                    mainUser = newUser();
                } 
                case 2 -> mainUser = getUser();
                default -> {
                    try {
                        BassProImage();
                    } catch (IOException e) {
                        System.out.println("no bass pro");
                    }
                }
            }
        }

        System.out.println("Welcome to the workout tracker!");
        System.out.println("What's the plan for today " + mainUser.getName() + "?");
        
        System.out.print("Select an option 1-4:\n1: Log workout\n2: View stats\n3: Change your weight or height\n4: Save & quit");
        int option = input.nextInt();

        switch (option) {
            case 1 -> {
                System.out.println("DEBUG: Log new workout flow");
            }
            case 2 -> {
                viewStats();
            }
            case 3 -> {
                    System.out.println("Would you like to change weight(1) or height(2)?");
                    int userOption = input.nextInt(); // user choice for changing weight or height
                switch (userOption) {
                    case 1 -> { 
                        changeUserWeight(mainUser, input.nextDouble()); // user input for new weight
                     }
                    case 2 -> { 
                        changeUserHeight(mainUser, input.nextDouble()); // user input for new height
                    }
                    default -> {
                        System.out.println("Invalid option. Please select 1 for weight or 2 for height.");
                    }
                }
            }
            case 4 -> {
                quitwrkt(mainUser);
                break;
            }
            case 99 -> {
                deleteSaveData();
                break;
            }
        }
        

    }

    /**
     * This method creates a new user object with the user specified parameters, saves it, and returns it.
     * @return User newUser.
     * @author Jose Lopez, Sami Achnine
     * @version 1.10
     */
    public static User newUser(){
        System.out.println("Please fill in the following sections.\nName: ");
        String uname = input.next();
        
        System.out.println("Weight: ");
        double uweight = input.nextDouble();
        
        System.out.println("Height (In cm): ");
        double uheight = input.nextDouble();
        
        User newUser = new User(uname, uweight, uheight);
        newUser.save();
        return newUser;
    }

    /**
     * This method gets the user from the userData.wrkt file and returns a new user with the info from there.
     * @return new User object
     * @author Jose Lopez
     * @version 1.00
     */
    public static User getUser(){
        Object[] saveData = SaveDataManager.readSaveData("userData.wrkt");
        String uname = saveData[0].toString();
        double uheight = (double)saveData[1];
        double uweight = (double)saveData[2];
        return new User(uname, uweight, uheight);
    }

    /**
     * Opens the bass pro shop pyramid image in your default image viewer (stored at OIP.webp)
     * @throws IOException
     * @author Rafal Toborek
     */
    public static void BassProImage() throws IOException {
        File imageFile = new File("OIP.webp");
        Desktop desktop = Desktop.getDesktop();

        desktop.open(imageFile);
    }

    
    /**
     * This method allows the user to view the stats of one of their saved workouts.
     * @author Sami Achnine, Claude assistance
     * @version 1.00
     */
    public static void viewStats() {
        File dir = new File("."); // current working directory

        File[] matches = dir.listFiles(f -> f.isFile() && f.getName().startsWith("workoutSession"));
        // array of files where, for each file in the directory which is a file and whose name starts with the string "workoutSession" 
        // above lines (119 & 121) were made by Claude

        if (matches == null) {
            System.out.println("No workouts were found to read from");
            return;
        }

        System.out.println("Please select a workout.");
        for (int i = 0; i < matches.length; i++) {
            System.out.println((i + 1) + ") " + matches[i].getName());
            System.out.println("Workout from: ");
            Object[] thisWorkout = SaveDataManager.readSaveData(matches[i].getName());
            GregorianCalendar thisWorkoutDate = (GregorianCalendar)thisWorkout[3];
            System.out.print(thisWorkoutDate);
        }
        
        int option = input.nextInt();
        if (option < 1 || option > matches.length) {
            System.out.println("A workout with that index doesn't exist");
        }

        String chosenFile = matches[option - 1].getName();
        Object[] chosenFileData = SaveDataManager.readSaveData(chosenFile);
        
        System.out.print("\n");
        System.out.println("This workout's stats:");
        
        // cFD -> chosenFileData
        String cFDId = chosenFileData[0].toString();
        String cFDExerciseType = chosenFileData[1].toString();
        int cFDDifficulty = (int)chosenFileData[2];
        GregorianCalendar cFDDate = (GregorianCalendar)chosenFileData[3];

        System.out.println("This workout's ID:\n" + cFDId);
        System.out.println("This workout's exercise type:\n" + cFDExerciseType);
        System.out.println("This workout's difficulty:\n" + cFDDifficulty);
        System.out.println("The date you did this workout:\n" + cFDDate);
    }

    /**
     * Changes the weight of the user object
     * @param mainUser The user object to change the weight of
     * @param input The new weight to set the user weight to in Kilograms
     * @author Rafal Toborek
     */
    public static void changeUserWeight(User mainUser, double input) {
            System.out.println("Set weight to weight:");
            mainUser.setWeight(input);
    }

    /**
     * Changes the height of the user object
     * @param mainUser The user object to change the height of
     * @param input The new height to set the user height to in centimeters
     * @author Rafal Toborek
     */
    public static void changeUserHeight(User mainUser, double input) {
        System.out.println("Set height to height:");
        mainUser.setHeight(input);
    }

    /**
     * This method takes the user, saves their data, and quits the program with exit code 0 (success).
     * @param mainUser
     * @author Elnatan Teaghes, Sami Achnine
     * @version 1.20
     */
    public static void quitwrkt(User mainUser) {
        mainUser.save();
        System.out.println("Goodbye!");
        System.exit(0);
    }

    /**
     * This method deletes all saved user data.
     * @author Elnatan Teaghes
     * @version 1.00
     */
    public static void deleteSaveData() {
        File saveFile = new File("userData.wrkt");
        if (saveFile.exists()) {
            if (saveFile.delete()) {
                System.out.println("Save data deleted successfully.");
            } else {
                System.out.println("Failed to delete save data.");
            }
        } else {
            System.out.println("No save data found to delete.");
        }
    }
}