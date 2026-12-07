/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Reads and writes the application's simple line-based user and workout save files.
 * @author Sami Achnine, AI
 */
public class SaveDataManager {
    private static final String WORKOUT_HEADER = "WorkoutSave1.01";
    private static final String USER_HEADER = "UserSave1.00";

    /**
     * Creates the legacy workout index file if it does not already exist.
     * @throws IOException if the file exists or cannot be created
     */
    public static void createSaveData() throws IOException {
        File saveFile = new File("workoutSession.wrkt");
        if (saveFile.exists()) {
            throw new IOException("Save file already exists but is trying to be created");
        }
        try (BufferedWriter output = new BufferedWriter(new FileWriter(saveFile))) {
            output.write("ejrsSaveFile1");
            output.newLine();
        }
    }

    /**
     * This method recieves an array of Objects, and writes the save data. This is the array of Objects to be saved. Must be in this order {id, exerciseType, difficulty, date} where difficulty is an int, exerciseType and id are Strings, and date is a GregorianCalendar.
     * @param data
     * @author Sami Achnine
     * @version 1.01
     */
    public static void saveDataReceiveWorkout(Object[] data, String wrktId) {
        try (BufferedWriter output = new BufferedWriter(new FileWriter("workoutSession" + wrktId + ".wrkt"))) {
            output.write(WORKOUT_HEADER);
            output.newLine();
            for (Object value : data) {
                output.write(String.valueOf(value));
                output.newLine();
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to save workout data", exception);
        }
    }

    /**
     * Writes a user's name, weight, and height to the user save file.
     * This method recieves an array of Obejcts, and writes the save data. In order to be read correctly after save, the array of objects must be in this order {name, weight, height} where name is a String and weight/height are both doubles.
     * @param data values in name, weight, height order
     * @author Sami Achnine
     * @version 1.01
     */
    public static void saveDataRecieveUser(Object[] data) {
        try (BufferedWriter output = new BufferedWriter(new FileWriter("userData.wrkt"))) {
            output.write(USER_HEADER);
            output.newLine();
            for (Object value : data) {
                output.write(String.valueOf(value));
                output.newLine();
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to save user data", exception);
        }
    }

    /** Deletes all saved profiles and workout records. */
    public static void clearAllSavedData() {
        File[] saveFiles = new File(".").listFiles(file -> {
            if (!file.isFile()) {
                return false;
            }
            String filename = file.getName();
            return isProfileFile(filename) || filename.equals("workoutSession.wrkt")
                    || filename.matches("workoutSession[A-Za-z0-9_-]{15}\\.wrkt");
        });
        if (saveFiles == null) {
            throw new IllegalStateException("Unable to find saved data files.");
        }
        for (File saveFile : saveFiles) {
            if (!saveFile.delete()) {
                throw new IllegalStateException("Unable to delete saved data file: " + saveFile.getName());
            }
        }
    }

    private static boolean isProfileFile(String filename) {
        return filename.equals("userData.wrkt")
                || filename.matches("userProfile-[0-9a-fA-F]{8}(-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}\\.wrkt");
    }

    /**
     * Reads a user or workout save file.
     * Workout records return all fields after the header, including optional type-specific values.
     * Existing four-field workout records remain supported.
     * @param filename file to read
     * @return the saved fields in order, or an empty array when the file is invalid or unavailable
     */
    public static Object[] readSaveData(String filename) {
        ArrayList<Object> data = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String header = reader.readLine();
            if (WORKOUT_HEADER.equals(header)) {
                String value;
                while ((value = reader.readLine()) != null) {
                    data.add(value);
                }
            } else if (USER_HEADER.equals(header)) {
                for (int index = 0; index < 3; index++) {
                    String value = reader.readLine();
                    if (value == null) {
                        return new Object[0];
                    }
                    data.add(value);
                }
            } else {
                return new Object[0];
            }
        } catch (IOException exception) {
            return new Object[0];
        }
        return data.toArray();
    }
}
