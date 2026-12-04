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
     * This method recieves an array of Objects, and writes the save data. This is the array of Objects to be saved. Must be in this order {id, exerciseType, difficulty, date} where difficulty is an int, exerciseType and id are Strings, and date is a GregorianCalendar.
     * @param data
     * @author Sami Achnine
     * @version 1.01
     */
    public static void saveDataReceiveWorkout(Object[] data, String wrktId) {
        try {
            java.io.BufferedWriter output = new java.io.BufferedWriter(new java.io.FileWriter("workoutSession" + wrktId + ".wrkt"));
            output.write("WorkoutSave1.00");
            output.newLine();

            for (int i = 0; i < data.length; i++) {
                output.write(String.valueOf(data[i]));
                output.newLine();
            }

            output.close();
        }
        catch (Exception e) {
            System.out.println("Error writing workout save data");
            e.printStackTrace();
        }
    }

    /**
     * This method recieves an array of Obejcts, and writes the save data. In order to be read correctly after save, the array of objects must be in this order {name, weight, height} where name is a String and weight/height are both doubles.
     * @param data
     * @author Sami Achnine
     * @version 1.01
     */
    public static void saveDataRecieveUser(Object[] data) {
        try {
            java.io.BufferedWriter output = new java.io.BufferedWriter(new java.io.FileWriter("userData.wrkt"));
            output.write("UserSave1.00");
            output.newLine();

            for (int i = 0; i < data.length; i++) {
                output.write(String.valueOf(data[i]));
                output.newLine();
            }

            output.close();
        }
        catch (Exception e) {
            System.out.println("Error writing user save data");
            e.printStackTrace();
        }
    }

    /**
     * This method reads the save data from the corresponding file and returns the object array.
     * @return An array of Objects in this format for Workouts: {id, exerciseType, difficulty, date}. 
     * In your own implementation, cast the Objects to their respective actual types.
     * @author Sami Achnine
     * @version 1.03
     */
    public static Object[] readSaveData(String filename) {
        ArrayList<Object> data = new ArrayList<>();

        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(filename));){
            String header = reader.readLine();

            // add more as the amount of things saved increases
            if (header.equals("WorkoutSave1.00")) {    
                data.add(reader.readLine()); // id
                data.add(reader.readLine()); // exerciseType
                data.add(reader.readLine()); // difficulty
                data.add(reader.readLine()); // date
            }
            else if (header.equals("UserSave1.00")) {
                data.add(reader.readLine()); // name
                data.add(reader.readLine()); // weight
                data.add(reader.readLine()); // height
            }
            else {
                throw new java.io.IOException("The save data was invalid.");
            }

            
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        
        return data.toArray();
    }
}
