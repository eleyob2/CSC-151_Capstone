/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.GregorianCalendar;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Application entry point and legacy console helpers for the workout tracker.
 * The desktop application starts through {@link GUI}.
 * @author All Group Members, AI
 */
public class Main {
    private static final Scanner input = new Scanner(System.in);

    /** Starts the desktop workout tracker. */
    public static void main(String[] args) {
        GUI.main(args);
    }

    /** Prompts for new user details, saves them, and returns the created profile. */
    public static User newUser() {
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
    public static User getUser() {
        Object[] saveData = SaveDataManager.readSaveData("userData.wrkt");
        if (saveData.length < 3) {
            throw new IllegalStateException("User save data is missing or invalid.");
        }
        String name = saveData[0].toString();
        double weight = Double.parseDouble(saveData[1].toString());
        double height = Double.parseDouble(saveData[2].toString());
        return new User(name, weight, height);
    }

    /** Opens the bundled OIP.webp image in the system image viewer. */
    public static void BassProImage() throws IOException {
        File imageFile = new File("OIP.webp");
        Desktop.getDesktop().open(imageFile);
    }

    /** Collects and saves a workout through the legacy console interface. */
    public static void logWorkoutFlow() {
        int workoutType = 0;
        while (workoutType != 1 && workoutType != 2 && workoutType != 3 && workoutType != 4) {
            try {
                System.out.println("What type of workout did you do?\nPress 1 for Cardio\nPress 2 for Strength\nPress 3 for Flexibility\nPress 4 for Sports");
                workoutType = input.nextInt();
                if (workoutType != 1 && workoutType != 2 && workoutType != 3 && workoutType != 4) {
                    System.out.println("Please enter a valid number.");
                }
            } catch (InputMismatchException exception) {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }

        input.nextLine();
        System.out.println("What type of exercise type did you do?");
        String exerciseType = input.nextLine();
        System.out.println("Rank the difficulty from 1-5?");
        int difficulty = input.nextInt();
        input.nextLine();
        System.out.println("What was the specific date? Ex: Dec 3 2026");
        String dateText = input.nextLine().trim();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d yyyy");
        LocalDate date;
        try {
            date = LocalDate.parse(dateText, formatter);
        } catch (DateTimeParseException exception) {
            System.out.println("Invalid date. Using today's date.");
            date = LocalDate.now();
        }
        GregorianCalendar workoutDate = new GregorianCalendar(
                date.getYear(), date.getMonthValue() - 1, date.getDayOfMonth());

        if (workoutType == 1) {
            System.out.println("Please enter your speed in meters per second.");
            int speed = input.nextInt();
            System.out.println("Enter your inclination as a percentage.");
            int inclination = input.nextInt();
            System.out.println("Enter the intensity of the workout from 1 to 10.");
            int intensity = input.nextInt();
            System.out.println("Enter your effort from 1 to 10.");
            int effort = input.nextInt();
            new CardioWorkout(exerciseType, difficulty, workoutDate,
                    speed, inclination, intensity, effort).save();
        } else if (workoutType == 3) {
            System.out.println("Please enter the duration of the workout in minutes.");
            int duration = input.nextInt();
            System.out.println("Please enter the number of stretches.");
            int numberOfStretches = input.nextInt();
            new FlexibilityWorkout(exerciseType, difficulty, workoutDate,
                    duration, numberOfStretches).save();
        } else if (workoutType == 4) {
            System.out.println("Please enter the duration of the workout in minutes.");
            int duration = input.nextInt();
            System.out.println("Please enter the intensity of the workout from 1 to 10.");
            int intensity = input.nextInt();
            System.out.println("Please enter the distance covered during the workout.");
            int distance = input.nextInt();
            new SportsWorkout(exerciseType, difficulty, workoutDate,
                    duration, intensity, distance).save();
        } else {
            System.out.println("Please enter your reps.");
            int reps = input.nextInt();
            System.out.println("Enter your sets.");
            int sets = input.nextInt();
            System.out.println("Enter the weight.");
            int weight = input.nextInt();
            new StrengthWorkout(exerciseType, difficulty, workoutDate,
                    reps, sets, weight).save();
        }
    }

    /** Displays the saved workouts through the legacy console interface. */
    public static void viewStats() {
        File[] matches = new File(".").listFiles(file ->
                file.isFile() && file.getName().startsWith("workoutSession")
                        && file.getName().endsWith(".wrkt"));
        if (matches == null || matches.length == 0) {
            System.out.println("No workouts were found.");
            return;
        }

        System.out.println("Please select a workout.");
        for (int i = 0; i < matches.length; i++) {
            System.out.println((i + 1) + ") " + matches[i].getName());
        }

        int option = input.nextInt();
        if (option < 1 || option > matches.length) {
            System.out.println("A workout with that index doesn't exist.");
            return;
        }

        Object[] data = SaveDataManager.readSaveData(matches[option - 1].getName());
        if (data.length < 4) {
            System.out.println("That workout could not be read.");
            return;
        }

        System.out.println("\nThis workout's stats:");
        System.out.println("This workout's ID:\n" + data[0]);
        System.out.println("This workout's exercise type:\n" + data[1]);
        System.out.println("This workout's difficulty:\n" + data[2]);
        System.out.println("The date you did this workout:\n" + data[3]);
    }

    /** Changes a user's weight. */
    public static void changeUserWeight(User mainUser, double weight) {
        mainUser.setWeight(weight);
    }

    /** Changes a user's height. */
    public static void changeUserHeight(User mainUser, double height) {
        mainUser.setHeight(height);
    }

    /** Saves the user and exits the legacy console application. */
    public static void quitwrkt(User mainUser) {
        mainUser.save();
        System.out.println("Goodbye!");
        System.exit(0);
    }

    /** Deletes the saved user profile. */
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
