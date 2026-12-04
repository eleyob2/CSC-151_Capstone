import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * Application entry point and legacy console helpers for the workout tracker.
 * The desktop application starts through {@link GUI}; the existing user and utility
 * methods remain available to other parts of the project.
 * @author AI
 */
public class Main {
    private static final Scanner input = new Scanner(System.in);

    /** Launches the workout tracker GUI. */
    public static void main(String[] args) {
        GUI.main(args);
    }

    /**
     * Prompts for new user details, saves them, and returns the created profile.
     * @return the saved user profile
     */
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

    /** Opens the project's bundled image with the system's default image viewer. */
    public static void BassProImage() throws IOException {
        File imageFile = new File("OIP.webp");
        Desktop.getDesktop().open(imageFile);
    }

    /** Prints the command-line farewell message. */
    public static void quitwrkt() {
        System.out.println("Goodbye!");
    }

    /** Deletes the legacy workout index file if it exists. */
    public static void deleteSaveData() {
        File saveFile = new File("workoutSession.wrkt");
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
