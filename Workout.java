/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */
import java.util.ArrayList;
import java.util.Base64;
import java.util.GregorianCalendar;
import java.security.SecureRandom;

/**
 * Common information and persistence behavior for a logged workout.
 * @author Sami Achnine, Elnatan Teaghes, AI
 */
public abstract class Workout implements Saveable {
    private String id;
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;

    /**
     * Creates a workout and assigns it a unique save identifier.
     * @param exerciseType the exercise name
     * @param difficulty perceived difficulty, from 1 to 5
     * @param date date and time of the workout
     */
    protected Workout(String exerciseType, int difficulty, GregorianCalendar date) {
        this.exerciseType = exerciseType;
        this.difficulty = difficulty;
        this.date = date;
        this.id = generateID();
    }

    /** @return a readable summary of this workout */
    @Override
    public String toString() {
        return "Workout: " + exerciseType + ", Difficulty: " + difficulty + ", Date: " + date.getTime();
    }

    /**
     * Generates a short URL-safe identifier for a workout save file.
     * @return a 15-character identifier
     */
    static String generateID() {
        byte[] idBytes = new byte[12];
        new SecureRandom().nextBytes(idBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(idBytes).substring(0, 15);
    }

    /** @return this workout's identifier */
    public String getID() { return id; }
    /** @return the exercise name */
    public String getExerciseType() { return exerciseType; }
    /** @return the difficulty rating */
    public int getDifficulty() { return difficulty; }
    /** @return the workout date */
    public GregorianCalendar getDate() { return date; }
    /** @param id identifier to restore from saved data */
    public void setID(String id) { this.id = id; }
    /** @param exerciseType new exercise name */
    public void setExerciseType(String exerciseType) { this.exerciseType = exerciseType; }
    /** @param difficulty new difficulty rating */
    public void setDifficulty(int difficulty) { this.difficulty = difficulty; }
    /** @param date new workout date */
    public void setDate(GregorianCalendar date) { this.date = date; }

    /**
     * Returns the type label saved with the base workout fields.
     * @return workout type label
     */
    protected String getWorkoutType() { return "Workout"; }

    /**
     * Returns subclass-specific values to persist after the base workout data.
     * @return additional save fields
     */
    protected Object[] getWorkoutDetails() { return new Object[0]; }

    /**
     * Checks whether the supplied identifier matches this workout.
     * @param id identifier to compare
     * @return true when the identifiers match
     */
    public boolean compareData(String id) { return id != null && id.equals(getID()); }

    /** Saves base workout fields and subclass-specific details using SaveDataManager. */
    @Override
    public void save() {
        ArrayList<Object> savedData = new ArrayList<>();
        savedData.add(id);
        savedData.add(exerciseType);
        savedData.add(difficulty);
        savedData.add(date);
        savedData.add(getWorkoutType());
        for (Object detail : getWorkoutDetails()) {
            savedData.add(detail);
        }
        SaveDataManager.saveDataReceiveWorkout(savedData.toArray(), id);
    }
}
