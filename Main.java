/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

import java.util.Scanner;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.GregorianCalendar;
import java.util.InputMismatchException;

/**
 * Application entry point and legacy console helpers for the workout tracker.
 * The desktop application starts through {@link GUI}; the existing user and utility
 * methods remain available to other parts of the project.
 * @author AI
 */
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
                logWorkoutFlow();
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
        

    /** Launches the workout tracker GUI. */
    public static void main(String[] args) {
        GUI.main(args);
    }

    /**
     * Prompts for new user details, saves them, and returns the created profile.
     * @return the saved user profile
     */
     * This method creates a new user object with the user specified parameters, saves it, and returns it.
     * @return User newUser.
     * @author Jose Lopez, Sami Achnine
     * @version 1.10
     */
    public static User newUser(){
        System.out.println("Please fill in the following sections.\nName: ");
        String name = input.next();
        System.out.println("Weight: ");
        double weight = input.nextDouble();
        System.out.println("Height (In cm): ");
        double height = input.nextDouble();

        User newUser = new User(name, weight, height);
        newUser.save();
        return newUser;
    }

    /**
     * Loads the saved user profile.
     * @return the restored profile
     * @throws IllegalStateException when user save data is missing or invalid
     */
     * This method gets the user from the userData.wrkt file and returns a new user with the info from there.
     * @return new User object
     * @author Jose Lopez
     * @version 1.00
     */
    public static User getUser(){
        Object[] saveData = SaveDataManager.readSaveData("userData.wrkt");
        if (saveData.length < 3) {
            throw new IllegalStateException("User save data is missing or invalid.");
        }
        String name = saveData[0].toString();
        double weight = Double.parseDouble(saveData[1].toString());
        double height = Double.parseDouble(saveData[2].toString());
        return new User(name, weight, height);
    }

    /** Opens the project's bundled image with the system's default image viewer. */
    /**
     * Opens the bass pro shop pyramid image in your default image viewer (stored at OIP.webp)
     * @throws IOException
     * @author Rafal Toborek
     */
    public static void BassProImage() throws IOException {
        File imageFile = new File("OIP.webp");
        Desktop.getDesktop().open(imageFile);
    }
  
    /**
     * Asks the user for the attributes needed for the abstract workout class and then asks the user for either cardio or strength input.
     *  @author Jose Lopez, Gemini
     *  @version 1.00
    */
    public static void logWorkoutFlow() {
        int optionwrkt = 0;
        boolean check = false;
        while(check == false){
            try{
            System.out.println("What type of workout did you do?\nPress 1 for Cardio\nPress 2 for Strength");
            optionwrkt = input.nextInt();
            if(optionwrkt == 1 || optionwrkt == 2){
                check = true;
            } else {
                System.out.println("Please enter a valid number.");
            }
            } catch (InputMismatchException e){
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
        System.out.println("What type of exercise type did you do? (Open ended)\n");
        String extype = input.next();
        System.out.println("Rank the difficulty from 1-10?");
        int rank = input.nextInt();
        System.out.println("What was the specific date? Ex: Dec 3 2026");
        String indate = input.nextLine();
      
        // Gemini helped me with greg
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d yyyy");
        LocalDate date = LocalDate.parse(indate, formatter);
        GregorianCalendar gregdate = new GregorianCalendar(
        date.getYear(),
        date.getMonthValue() -1,
        date.getDayOfMonth()
        );
      
        // Gemini finished gregdate
        if(optionwrkt == 1) {
            System.out.println("Please enter your speed in meters per second as an integer. Ex: 5 would translate to 5 m/s");
            int uspeed = input.nextInt();
            System.out.println("Enter your inclination as a percentage (integer). Ex: 10 means 10% incline");
            int uinc = input.nextInt();
            System.out.println("Enter the intensity of the workout as a ranking from 1 to 10.");
            int uint = input.nextInt();
            System.out.println("Enter your effort as a ranking from 1 to 10.");
            int ueff = input.nextInt();
            CardioWorkout workout = new CardioWorkout(extype, rank, gregdate, uspeed, uinc, uint, ueff);
            workout.save();
        } else {
            System.out.println("Please enter your reps as an integer.");
            int ureps = input.nextInt();
            System.out.println("Enter your sets.");
            int usets = input.nextInt();
            System.out.println("Enter the weight.");
            int uweight = input.nextInt();
            StrengthWorkout workout = new StrengthWorkout(extype, rank, gregdate, ureps, usets, uweight);
            workout.save(); 
        }
    }

    
    /**
     * This method allows the user to view the stats of one of their saved workouts.
     * @author Sami Achnine, Claude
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

    /** Deletes the legacy workout index file if it exists. */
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
