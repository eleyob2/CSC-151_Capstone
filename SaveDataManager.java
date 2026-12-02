import java.util.ArrayList;

public class SaveDataManager {

    /**
     * This method creates the save data, by creating the workoutSession.wrkt file and putting the header at the top.
     * @throws java.io.IOException: Exception from PrintWriter
     * @author Sami Achnine
     * @version 1.01
     */
    public static void createSaveData() throws java.io.IOException {
        java.io.File saveFile = new java.io.File("workoutSession.wrkt");
        if (saveFile.exists()) {
            throw new java.io.IOException("Save file already exists but is trying to be created");
        }
        else {
            java.io.BufferedWriter output = new java.io.BufferedWriter(new java.io.FileWriter(saveFile));
            output.write("ejrsSaveFile1");
            output.newLine();
            output.close();
            return;
        }
    }

    /**
     * This method recieves an array of Objects, and writes the save data.
     * @param data: This is the array of Objects to be saved. Must be in this order {id, exerciseType, difficulty, date}
     * where difficulty is an int, exerciseType and id are Strings, and date is a GregorianCalendar.
     * @author Sami Achnine
     * @version 1.01
     */
    public static void saveDataReceive(Object[] data) {
        try {
            java.io.BufferedWriter output = new java.io.BufferedWriter(new java.io.FileWriter("workoutSession.wrkt"));
            output.write("ejrsSaveFile1");
            output.newLine();

            for (int i = 0; i < data.length; i++) {
                output.write(String.valueOf(data[i]));
                output.newLine();
            }

            output.close();
        }
        catch (Exception e) {
            System.out.println("Error writing save data");
            e.printStackTrace();
        }
    }

    /**
     * This method reads the save data from the workoutSession file and returns the object array.
     * @return An array of Objects in this format: {id, exerciseType, difficulty, date}. 
     * In your own implementation, cast the Objects to their respective actual types.
     * @author Sami Achnine
     * @version 1.01
     */
    public static Object[] readSaveData() {
        java.util.ArrayList<Object> data = new java.util.ArrayList<>();

        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("workoutSession.wrkt"));
            String header = reader.readLine();
            if (!header.equals("ejrsSaveFile1")) {
                throw new java.io.IOException("Save file invalid");
            }

            // add more as the amount of things saved increases
            data.add(reader.readLine()); // id
            data.add(reader.readLine()); // exerciseType
            data.add(reader.readLine()); // difficulty
            data.add(reader.readLine()); // date
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        
        return data.toArray();
    }
}
