/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

import java.util.GregorianCalendar;
import java.util.Base64;
import java.security.SecureRandom;

public abstract class Workout implements Saveable {
    private String id;
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;

    /**
     * Creates a workout object with all the specified parameters, as well as generating an ID using the corresponding method.
     * @param exerciseType The type of exercise that the user did, not whether it is cardio or strength, though.
     * @param difficulty How difficult the user found the workout
     * @param date The time and date when they worked out.
     */
    protected Workout(String exerciseType, int difficulty, GregorianCalendar date) {
        this.exerciseType = exerciseType;
        this.difficulty = difficulty;
        this.date = date;
        this.id = generateID();
    }

    /**    (non-Javadoc)
     * The toString() variation for this object type.
     * @see java.lang.Object#toString()
     */
    @Override 
    public String toString() {
        return "Workout: " + this.exerciseType + ", Difficulty: " + this.difficulty + ", Date: " + this.date.getTime();
    }

    /**
     * Generates a short (15 characters) Base64 ID using a securely made random string of bytes.
     * @return String - The ID of the object to be used in the constructor.
     */
    static String generateID() {
        byte[] idBytes = new byte[12];
        new SecureRandom().nextBytes(idBytes);
        String newID = Base64.getUrlEncoder().withoutPadding().encodeToString(idBytes).substring(0, 15);
        System.out.println("DEBUG: new id = " + newID);
        return newID;
    }

    /**
     * Getter for the ID data field
     * @return The ID data field for this Workout
     */
    public String getID() {
        return this.id;
    }

    /**
     * Getter for the exercise type data field
     * @return The exercise type data field for this Workout
     */
    public String getExerciseType() {
        return this.exerciseType;
    }

    /**
     * Getter for the difficulty data field
     * @return The difficulty data field for this object
     */
    public int getDifficulty() {
        return this.difficulty;
    }

    /**
     * Getter for the date data field
     * @return The date data field for this object
     */
    public GregorianCalendar getDate() {
        return this.date;
    }

    /**
     * Setter for the ID data field; Do not use unless restoring previous save data.
     * @param id The ID to give this Workout.
     */
    public void setID(String id) {
        this.id = id;
    }

    /**
     * Setter for the exercise type field.
     * @param id The exercise type to give this Workout.
     */
    public void setExerciseType(String exerciseType) {
        this.exerciseType = exerciseType;
    }

    /**
     * Setter for the difficulty type field.
     * @param id The difficulty to give this Workout.
     */
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Setter for the date field.
     * @param id The date to give this Workout.
     */
    public void setDate(GregorianCalendar date) {
        this.date = date;
    }

    /**
     * Checks whether the given ID matches this workout's ID.
     * @param id The ID to compare
     * @return true if the IDs match
     */
    public boolean compareData(String id) {
        return id != null && id.equals(getID());
    }

    /**    (non-Javadoc)
     * Workout saveable inteface implementation
     * @see Saveable#save()
     */
    @Override
    public void save() {
        Object[] savedObject = new Object[] { id, exerciseType, difficulty, date };
        SaveDataManager.saveDataReceiveWorkout(savedObject, this.id);
    }
}
