import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Reads and writes the application's simple line-based user and workout save files.
 * @author AI
 */
public class SaveDataManager {
    private static final String WORKOUT_HEADER = "WorkoutSave1.00";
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
     * Writes one workout record to its own file.
     * The first four data values remain ID, exercise, difficulty, and date for compatibility;
     * optional type and subtype values follow them.
     * @param data fields to write in order
     * @param workoutId identifier used in the workout filename
     */
    public static void saveDataReceiveWorkout(Object[] data, String workoutId) {
        File saveFile = new File("workoutSession" + workoutId + ".wrkt");
        try (BufferedWriter output = new BufferedWriter(new FileWriter(saveFile))) {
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
     * @param data values in name, weight, height order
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
